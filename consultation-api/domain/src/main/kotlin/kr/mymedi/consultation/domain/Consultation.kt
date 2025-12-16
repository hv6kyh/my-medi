package kr.mymedi.consultation.domain

import java.math.BigDecimal
import java.time.LocalDateTime

data class Consultation(
    val id: Long? = null,
    val userId: Long,
    val doctorId: Long,
    val symptom: String,
    val consultationFee: BigDecimal = BigDecimal.ZERO,
    val prescription: String? = null,
    val status: ConsultationStatus = ConsultationStatus.PENDING,
    val scheduledAt: LocalDateTime,
    val completedAt: LocalDateTime? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun complete(): Consultation {
        require(status == ConsultationStatus.IN_PROGRESS) {
            "Cannot complete consultation that is not in progress"
        }
        return copy(
            status = ConsultationStatus.COMPLETED,
            completedAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now(),
        )
    }

    fun start(): Consultation {
        require(status == ConsultationStatus.PENDING) {
            "Cannot start consultation that is not pending"
        }
        return copy(
            status = ConsultationStatus.IN_PROGRESS,
            updatedAt = LocalDateTime.now(),
        )
    }

    fun cancel(): Consultation {
        require(status == ConsultationStatus.PENDING) {
            "Cannot cancel consultation that is not pending"
        }
        return copy(
            status = ConsultationStatus.CANCELLED,
            updatedAt = LocalDateTime.now(),
        )
    }
}

enum class ConsultationStatus {
    PENDING,
    IN_PROGRESS,
    COMPLETED,
    CANCELLED,
}
