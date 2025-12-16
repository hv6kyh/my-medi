package kr.mymedi.consultation.messaging

import kr.mymedi.consultation.application.dto.ConsultationCreateDto
import kr.mymedi.consultation.application.port.inbound.CreateConsultationUseCase
import kr.mymedi.consultation.application.port.inbound.UpdateConsultationUseCase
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
import java.time.LocalDateTime
import java.util.Properties

class ConsultationEventPublishingTest : KafkaIntegrationTestBase() {

    @Autowired
    private lateinit var createConsultationUseCase: CreateConsultationUseCase

    @Autowired
    private lateinit var updateConsultationUseCase: UpdateConsultationUseCase

    @Test
    fun `should publish ConsultationCompleted event when consultation is completed`() {
        // Given
        val consultation = createConsultationUseCase.createConsultation(
            ConsultationCreateDto(
                userId = 1L,
                doctorId = 1L,
                symptom = "Test symptom",
                consultationFee = BigDecimal("50000"),
                scheduledAt = LocalDateTime.now().plusDays(1),
            )
        )

        val consumer = createConsumer()
        consumer.subscribe(listOf("consultation-events"))

        // When
        updateConsultationUseCase.completeConsultation(
            id = consultation.id!!,
            prescription = "Test prescription",
        )

        // Then
        val records: ConsumerRecords<String, Map<String, Any>> = consumer.poll(Duration.ofSeconds(10))
        assertThat(records.count()).isGreaterThan(0)

        val record = records.first()
        assertThat(record.key()).isNotNull()
        assertThat(record.value()["eventType"]).isEqualTo("ConsultationCompleted")
        assertThat(record.value()["consultationId"]).isEqualTo(consultation.id!!.toInt())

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
