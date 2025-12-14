package kr.mymedi.delivery.application.port.outbound

import kr.mymedi.delivery.domain.Delivery
import kr.mymedi.delivery.domain.DeliveryStatus

interface DeliveryProjection {
    fun findByDispensingId(dispensingId: Long): Delivery?

    fun findByUserId(userId: Long): List<Delivery>

    fun findByTrackingNumber(trackingNumber: String): Delivery?

    fun findByStatus(status: DeliveryStatus): List<Delivery>
}
