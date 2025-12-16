package kr.mymedi.consultation.application.dto

import kr.mymedi.consultation.domain.Consultation
import kr.mymedi.consultation.domain.ConsultationStatus
import java.math.BigDecimal
import java.time.LocalDateTime

data class ConsultationDto(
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
        fun from(consultation: Consultation): ConsultationDto {
            return ConsultationDto(
                id = consultation.id!!,
                userId = consultation.userId,
                doctorId = consultation.doctorId,
                symptom = consultation.symptom,
                consultationFee = consultation.consultationFee,
                prescription = consultation.prescription,
                status = consultation.status,
                scheduledAt = consultation.scheduledAt,
                completedAt = consultation.completedAt,
                createdAt = consultation.createdAt,
                updatedAt = consultation.updatedAt,
            )
        }
    }
}

data class ConsultationCreateDto(
    val userId: Long,
    val doctorId: Long,
    val symptom: String,
    val consultationFee: BigDecimal,
    val scheduledAt: LocalDateTime,
)
