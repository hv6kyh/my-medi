package kr.mymedi.dispensing.messaging

import kr.mymedi.dispensing.application.port.inbound.CreateDispensingUseCase
import kr.mymedi.dispensing.application.port.inbound.DispensingCreateCommand
import kr.mymedi.dispensing.application.port.inbound.UpdateDispensingUseCase
import org.apache.kafka.clients.consumer.ConsumerConfig
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.common.serialization.StringDeserializer
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.kafka.support.serializer.JsonDeserializer
import java.math.BigDecimal
import java.time.Duration
import java.util.Properties

class DispensingEventPublishingTest : KafkaIntegrationTestBase() {

    @Autowired
    private lateinit var createDispensingUseCase: CreateDispensingUseCase

    @Autowired
    private lateinit var updateDispensingUseCase: UpdateDispensingUseCase

    @Test
    fun `should publish DispensingPriceConfirmed event when dispensing is created`() {
        // Given
        val consumer = createConsumer()
        consumer.subscribe(listOf("dispensing-events"))

        // When
        val dispensing = createDispensingUseCase.createDispensing(
            DispensingCreateCommand(
                consultationId = 1L,
                userId = 1L,
                pharmacyId = 1L,
                prescription = "Test prescription",
                dispensingFee = BigDecimal("15000"),
                correlationId = "test-correlation-id",
            )
        )

        // Then
        val records: ConsumerRecords<String, Map<String, Any>> = consumer.poll(Duration.ofSeconds(10))
        assertThat(records.count()).isGreaterThan(0)

        val record = records.first()
        assertThat(record.key()).isEqualTo("test-correlation-id")
        assertThat(record.value()["eventType"]).isEqualTo("DispensingPriceConfirmed")
        assertThat(record.value()["dispensingId"]).isEqualTo(dispensing.id!!.toInt())

        consumer.close()
    }

    @Test
    fun `should publish DispensingCompleted event when dispensing is completed`() {
        // Given
        val dispensing = createDispensingUseCase.createDispensing(
            DispensingCreateCommand(
                consultationId = 2L,
                userId = 1L,
                pharmacyId = 1L,
                prescription = "Test prescription",
                dispensingFee = BigDecimal("15000"),
                correlationId = "test-correlation-id-2",
            )
        )

        // Start preparing first
        updateDispensingUseCase.startPreparing(dispensing.id!!)

        val consumer = createConsumer()
        consumer.subscribe(listOf("dispensing-events"))

        // When
        updateDispensingUseCase.completeDispensing(dispensing.id!!)

        // Then
        val records: ConsumerRecords<String, Map<String, Any>> = consumer.poll(Duration.ofSeconds(10))

        val completedEvent = records.filter { it.value()["eventType"] == "DispensingCompleted" }.firstOrNull()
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
