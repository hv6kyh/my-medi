package kr.mymedi.delivery.application.port.outbound

import kr.mymedi.delivery.domain.Delivery

interface DeliveryRepository {
    fun save(delivery: Delivery): Delivery

    fun findById(id: Long): Delivery?

    fun deleteById(id: Long)
}
