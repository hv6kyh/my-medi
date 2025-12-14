package kr.mymedi.consultation.api.response

import kr.mymedi.consultation.application.dto.ConsultationDto
import kr.mymedi.consultation.domain.ConsultationStatus
import java.time.LocalDateTime

data class ConsultationResponse(
    val id: Long,
    val userId: Long,
    val doctorId: Long,
    val symptom: String,
    val status: ConsultationStatus,
    val scheduledAt: LocalDateTime,
    val completedAt: LocalDateTime?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
) {
    companion object {
        fun from(dto: ConsultationDto): ConsultationResponse {
            return ConsultationResponse(
                id = dto.id,
                userId = dto.userId,
                doctorId = dto.doctorId,
                symptom = dto.symptom,
                status = dto.status,
                scheduledAt = dto.scheduledAt,
                completedAt = dto.completedAt,
                createdAt = dto.createdAt,
                updatedAt = dto.updatedAt,
            )
        }
    }
}
