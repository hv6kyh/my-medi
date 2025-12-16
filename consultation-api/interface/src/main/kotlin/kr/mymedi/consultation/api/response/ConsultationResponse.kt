package kr.mymedi.consultation.api.response

import kr.mymedi.consultation.application.dto.ConsultationDto
import kr.mymedi.consultation.domain.ConsultationStatus
import java.math.BigDecimal
import java.time.LocalDateTime

data class ConsultationResponse(
    val id: Long,
    val userId: Long,
    val doctorId: Long,
    val symptom: String,
    val consultationFee: BigDecimal,
    val prescription: String?,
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
                consultationFee = dto.consultationFee,
                prescription = dto.prescription,
                status = dto.status,
                scheduledAt = dto.scheduledAt,
                completedAt = dto.completedAt,
                createdAt = dto.createdAt,
                updatedAt = dto.updatedAt,
            )
        }
    }
}
