package kr.mymedi.consultation.api.request

import java.time.LocalDateTime

data class ConsultationCreateRequest(
    val userId: Long,
    val doctorId: Long,
    val symptom: String,
    val scheduledAt: LocalDateTime,
)
