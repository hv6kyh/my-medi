package kr.mymedi.delivery.application.port.inbound

import kr.mymedi.delivery.domain.Delivery

interface UpdateDeliveryUseCase {
    fun startDelivery(
        id: Long,
        trackingNumber: String,
    ): Delivery

    fun completeDelivery(id: Long): Delivery

    fun cancelDelivery(id: Long): Delivery
}
