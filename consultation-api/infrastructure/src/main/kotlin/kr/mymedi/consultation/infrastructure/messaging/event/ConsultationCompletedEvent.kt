package kr.mymedi.consultation.infrastructure.messaging.event

import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.UUID

data class ConsultationCompletedEvent(
    val eventId: String = UUID.randomUUID().toString(),
    val eventType: String = "ConsultationCompleted",
    val correlationId: String,
    val occurredAt: LocalDateTime = LocalDateTime.now(),
    val consultationId: Long,
    val userId: Long,
    val doctorId: Long,
    val consultationFee: BigDecimal,
    val prescription: String,
    val referenceType: String = "CONSULTATION_FEE",
    val referenceId: Long,
    val amount: BigDecimal,
)
