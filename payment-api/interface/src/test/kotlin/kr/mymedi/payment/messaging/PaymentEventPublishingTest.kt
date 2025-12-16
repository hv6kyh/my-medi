package kr.mymedi.payment.messaging

import kr.mymedi.payment.application.port.inbound.ProcessPaymentUseCase
import kr.mymedi.payment.domain.PaymentReferenceType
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

class PaymentEventPublishingTest : KafkaIntegrationTestBase() {

    @Autowired
    private lateinit var processPaymentUseCase: ProcessPaymentUseCase

    @Test
    fun `should publish PaymentPaid event when payment is processed`() {
        // Given
        val consumer = createConsumer()
        consumer.subscribe(listOf("payment-events"))

        // When
        val payment = processPaymentUseCase.processPayment(
            userId = 1L,
            amount = BigDecimal("50000"),
            referenceType = PaymentReferenceType.CONSULTATION_FEE,
            referenceId = 1L,
            correlationId = "test-correlation-id",
        )

        // Then
        val records: ConsumerRecords<String, Map<String, Any>> = consumer.poll(Duration.ofSeconds(10))
        assertThat(records.count()).isGreaterThan(0)

        val record = records.first()
        assertThat(record.key()).isEqualTo("test-correlation-id")
        assertThat(record.value()["paymentId"]).isEqualTo(payment.id!!.toInt())
        assertThat(record.value()["referenceType"]).isEqualTo("CONSULTATION_FEE")

        consumer.close()
    }

    private fun createConsumer(): KafkaConsumer<String, Map<String, Any>> {
        val props = Properties().apply {
            put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaContainer.bootstrapServers)
            put(ConsumerConfig.GROUP_ID_CONFIG, "test-consumer-group")
            put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer::class.java)
            put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer::class.java)
            put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest")
            put(JsonDeserializer.TRUSTED_PACKAGES, "*")
        }
        return KafkaConsumer(props)
    }
}
