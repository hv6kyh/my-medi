package kr.mymedi.delivery.infrastructure.messaging.event

import java.time.LocalDateTime
import java.util.UUID

data class DeliveryCompletedEvent(
    val eventId: String = UUID.randomUUID().toString(),
    val eventType: String = "DeliveryCompleted",
    val correlationId: String,
    val occurredAt: LocalDateTime = LocalDateTime.now(),
    val deliveryId: Long,
    val userId: Long,
)
