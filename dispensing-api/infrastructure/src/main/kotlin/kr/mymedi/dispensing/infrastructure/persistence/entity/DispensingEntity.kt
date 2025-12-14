package kr.mymedi.dispensing.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import kr.mymedi.dispensing.domain.Dispensing
import kr.mymedi.dispensing.domain.DispensingStatus
import java.time.LocalDateTime

@Entity
@Table(name = "dispensings")
class DispensingEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    @Column(nullable = false)
    val consultationId: Long,
    @Column(nullable = false)
    val pharmacyId: Long,
    @Column(nullable = false, length = 2000)
    val prescription: String,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: DispensingStatus,
    val dispensedAt: LocalDateTime? = null,
    @Column(nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    @Column(nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun toDomain(): Dispensing {
        return Dispensing(
            id = id,
            consultationId = consultationId,
            pharmacyId = pharmacyId,
            prescription = prescription,
            status = status,
            dispensedAt = dispensedAt,
            createdAt = createdAt,
            updatedAt = updatedAt,
        )
    }

    companion object {
        fun from(domain: Dispensing): DispensingEntity {
            return DispensingEntity(
                id = domain.id,
                consultationId = domain.consultationId,
                pharmacyId = domain.pharmacyId,
                prescription = domain.prescription,
                status = domain.status,
                dispensedAt = domain.dispensedAt,
                createdAt = domain.createdAt,
                updatedAt = domain.updatedAt,
            )
        }
    }
}
