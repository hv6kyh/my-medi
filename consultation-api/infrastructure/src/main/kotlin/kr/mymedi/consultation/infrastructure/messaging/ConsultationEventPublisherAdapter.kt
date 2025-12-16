package kr.mymedi.consultation.infrastructure.messaging

import kr.mymedi.consultation.application.port.outbound.ConsultationEventPublisher
import kr.mymedi.consultation.infrastructure.messaging.event.ConsultationCompletedEvent
import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component
import java.math.BigDecimal

@Component
class ConsultationEventPublisherAdapter(
    private val kafkaTemplate: KafkaTemplate<String, Any>,
) : ConsultationEventPublisher {
    private val logger = LoggerFactory.getLogger(javaClass)

    companion object {
        const val CONSULTATION_EVENTS_TOPIC = "consultation-events"
    }

    override fun publishConsultationCompleted(
        consultationId: Long,
        userId: Long,
        doctorId: Long,
        consultationFee: BigDecimal,
        prescription: String,
        correlationId: String,
    ) {
        val event = ConsultationCompletedEvent(
            correlationId = correlationId,
            consultationId = consultationId,
            userId = userId,
            doctorId = doctorId,
            consultationFee = consultationFee,
            prescription = prescription,
            referenceType = "CONSULTATION_FEE",
            referenceId = consultationId,
            amount = consultationFee,
        )

        logger.info("Publishing ConsultationCompleted event: correlationId={}, consultationId={}", correlationId, consultationId)
        kafkaTemplate.send(CONSULTATION_EVENTS_TOPIC, correlationId, event)
    }
}
