package kr.mymedi.delivery.messaging

import kr.mymedi.delivery.application.port.inbound.CreateDeliveryUseCase
import kr.mymedi.delivery.application.port.inbound.DeliveryCreateCommand
import kr.mymedi.delivery.application.port.inbound.UpdateDeliveryUseCase
import org.apache.kafka.clients.consumer.ConsumerConfig
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.common.serialization.StringDeserializer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.kafka.support.serializer.JsonDeserializer
import java.time.Duration
import java.util.Properties

class DeliveryEventPublishingTest : KafkaIntegrationTestBase() {

    @Autowired
    private lateinit var createDeliveryUseCase: CreateDeliveryUseCase

    @Autowired
    private lateinit var updateDeliveryUseCase: UpdateDeliveryUseCase

    @Test
    fun `should publish DeliveryStarted event when delivery is started`() {
        // Given
        val delivery = createDeliveryUseCase.createDelivery(
            DeliveryCreateCommand(
                dispensingId = 1L,
                userId = 1L,
                address = "Test Address",
                correlationId = "test-correlation-id",
            )
        )

        val consumer = createConsumer()
        consumer.subscribe(listOf("delivery-events"))

        // When
        updateDeliveryUseCase.startDelivery(delivery.id!!, "TRACK123456")

        // Then
        val records: ConsumerRecords<String, Map<String, Any>> = consumer.poll(Duration.ofSeconds(10))
        assertThat(records.count()).isGreaterThan(0)

        val record = records.first()
        assertThat(record.key()).isEqualTo("test-correlation-id")
        assertThat(record.value()["eventType"]).isEqualTo("DeliveryStarted")
        assertThat(record.value()["trackingNumber"]).isEqualTo("TRACK123456")

        consumer.close()
    }

    @Test
    fun `should publish DeliveryCompleted event when delivery is completed`() {
        // Given
        val delivery = createDeliveryUseCase.createDelivery(
            DeliveryCreateCommand(
                dispensingId = 2L,
                userId = 1L,
                address = "Test Address",
                correlationId = "test-correlation-id-2",
            )
        )

        // Start delivery first
        updateDeliveryUseCase.startDelivery(delivery.id!!, "TRACK789012")

        val consumer = createConsumer()
        consumer.subscribe(listOf("delivery-events"))

        // When
        updateDeliveryUseCase.completeDelivery(delivery.id!!)

        // Then
        val records: ConsumerRecords<String, Map<String, Any>> = consumer.poll(Duration.ofSeconds(10))

        val completedEvent = records.filter { it.value()["eventType"] == "DeliveryCompleted" }.firstOrNull()
        assertThat(completedEvent).isNotNull
        assertThat(completedEvent!!.key()).isEqualTo("test-correlation-id-2")

        consumer.close()
    }

    private fun createConsumer(): KafkaConsumer<String, Map<String, Any>> {
        val props = Properties().apply {
            put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaContainer.bootstrapServers)
            put(ConsumerConfig.GROUP_ID_CONFIG, "test-consumer-group-${System.currentTimeMillis()}")
            put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer::class.java)
            put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer::class.java)
            put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest")
            put(JsonDeserializer.TRUSTED_PACKAGES, "*")
        }
        return KafkaConsumer(props)
    }
}
