package kr.mymedi.delivery.domain

import java.time.LocalDateTime

data class Delivery(
    val id: Long? = null,
    val dispensingId: Long,
    val userId: Long,
    val address: String,
    val correlationId: String,
    val status: DeliveryStatus = DeliveryStatus.PENDING,
    val trackingNumber: String? = null,
    val deliveredAt: LocalDateTime? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun startDelivery(trackingNumber: String): Delivery {
        require(status == DeliveryStatus.PENDING) {
            "Cannot start delivery that is not pending"
        }
        return copy(
            status = DeliveryStatus.IN_TRANSIT,
            trackingNumber = trackingNumber,
            updatedAt = LocalDateTime.now(),
        )
    }

    fun complete(): Delivery {
        require(status == DeliveryStatus.IN_TRANSIT) {
            "Cannot complete delivery that is not in transit"
        }
        return copy(
            status = DeliveryStatus.DELIVERED,
            deliveredAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now(),
        )
    }

    fun cancel(): Delivery {
        require(status in listOf(DeliveryStatus.PENDING, DeliveryStatus.IN_TRANSIT)) {
            "Cannot cancel delivery that is already delivered or cancelled"
        }
        return copy(
            status = DeliveryStatus.CANCELLED,
            updatedAt = LocalDateTime.now(),
        )
    }
}

enum class DeliveryStatus {
    PENDING,
    IN_TRANSIT,
    DELIVERED,
    CANCELLED,
}
