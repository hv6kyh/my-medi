package kr.mymedi.delivery.application.port.inbound

import kr.mymedi.delivery.domain.Delivery

interface GetDeliveryUseCase {
    fun getDelivery(id: Long): Delivery

    fun getDeliveryByDispensingId(dispensingId: Long): Delivery?

    fun getDeliveryByTrackingNumber(trackingNumber: String): Delivery?
}
