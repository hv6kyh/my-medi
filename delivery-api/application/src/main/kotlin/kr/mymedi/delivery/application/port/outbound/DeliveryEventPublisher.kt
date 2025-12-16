package kr.mymedi.delivery.application.port.outbound

interface DeliveryEventPublisher {
    fun publishStarted(
        deliveryId: Long,
        userId: Long,
        address: String,
        trackingNumber: String,
        correlationId: String,
    )

    fun publishCompleted(
        deliveryId: Long,
        userId: Long,
        correlationId: String,
    )
}
