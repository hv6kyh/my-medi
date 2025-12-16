package kr.mymedi.consultation.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import kr.mymedi.consultation.domain.Consultation
import kr.mymedi.consultation.domain.ConsultationStatus
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "consultations")
class ConsultationEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    @Column(nullable = false)
    val userId: Long,
    @Column(nullable = false)
    val doctorId: Long,
    @Column(nullable = false, length = 1000)
    val symptom: String,
    @Column(nullable = false, precision = 10, scale = 2)
    val consultationFee: BigDecimal = BigDecimal.ZERO,
    @Column(length = 2000)
    val prescription: String? = null,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: ConsultationStatus,
    @Column(nullable = false)
    val scheduledAt: LocalDateTime,
    val completedAt: LocalDateTime? = null,
    @Column(nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    @Column(nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun toDomain(): Consultation {
        return Consultation(
            id = id,
            userId = userId,
            doctorId = doctorId,
            symptom = symptom,
            consultationFee = consultationFee,
            prescription = prescription,
            status = status,
            scheduledAt = scheduledAt,
            completedAt = completedAt,
            createdAt = createdAt,
            updatedAt = updatedAt,
        )
    }

    companion object {
        fun from(domain: Consultation): ConsultationEntity {
            return ConsultationEntity(
                id = domain.id,
                userId = domain.userId,
                doctorId = domain.doctorId,
                symptom = domain.symptom,
                consultationFee = domain.consultationFee,
                prescription = domain.prescription,
                status = domain.status,
                scheduledAt = domain.scheduledAt,
                completedAt = domain.completedAt,
                createdAt = domain.createdAt,
                updatedAt = domain.updatedAt,
            )
        }
    }
}
