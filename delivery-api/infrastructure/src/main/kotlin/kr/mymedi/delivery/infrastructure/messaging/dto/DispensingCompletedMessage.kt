package kr.mymedi.delivery.infrastructure.messaging.dto

data class DispensingCompletedMessage(
    val correlationId: String,
    val dispensingId: Long,
    val userId: Long,
    val pharmacyId: Long,
)
