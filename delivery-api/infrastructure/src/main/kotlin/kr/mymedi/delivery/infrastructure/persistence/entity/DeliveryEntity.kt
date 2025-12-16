package kr.mymedi.delivery.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import kr.mymedi.delivery.domain.Delivery
import kr.mymedi.delivery.domain.DeliveryStatus
import java.time.LocalDateTime

@Entity
@Table(name = "deliveries")
class DeliveryEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    @Column(nullable = false)
    val dispensingId: Long,
    @Column(nullable = false)
    val userId: Long,
    @Column(nullable = false, length = 500)
    val address: String,
    @Column(nullable = false)
    val correlationId: String,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: DeliveryStatus,
    val trackingNumber: String? = null,
    val deliveredAt: LocalDateTime? = null,
    @Column(nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    @Column(nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun toDomain(): Delivery {
        return Delivery(
            id = id,
            dispensingId = dispensingId,
            userId = userId,
            address = address,
            correlationId = correlationId,
            status = status,
            trackingNumber = trackingNumber,
            deliveredAt = deliveredAt,
            createdAt = createdAt,
            updatedAt = updatedAt,
        )
    }

    companion object {
        fun from(domain: Delivery): DeliveryEntity {
            return DeliveryEntity(
                id = domain.id,
                dispensingId = domain.dispensingId,
                userId = domain.userId,
                address = domain.address,
                correlationId = domain.correlationId,
                status = domain.status,
                trackingNumber = domain.trackingNumber,
                deliveredAt = domain.deliveredAt,
                createdAt = domain.createdAt,
                updatedAt = domain.updatedAt,
            )
        }
    }
}
