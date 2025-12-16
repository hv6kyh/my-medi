package kr.mymedi.delivery.application.port.inbound

import kr.mymedi.delivery.domain.Delivery

data class DeliveryCreateCommand(
    val dispensingId: Long,
    val userId: Long,
    val address: String,
    val correlationId: String,
)

interface CreateDeliveryUseCase {
    fun createDelivery(command: DeliveryCreateCommand): Delivery
}
