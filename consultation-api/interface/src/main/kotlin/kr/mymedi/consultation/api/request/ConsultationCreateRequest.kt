package kr.mymedi.consultation.api.request

import java.math.BigDecimal
import java.time.LocalDateTime

data class ConsultationCreateRequest(
    val userId: Long,
    val doctorId: Long,
    val symptom: String,
    val consultationFee: BigDecimal,
    val scheduledAt: LocalDateTime,
)

data class ConsultationCompleteRequest(
    val prescription: String,
)
