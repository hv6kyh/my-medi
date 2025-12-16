package kr.mymedi.dispensing.infrastructure.messaging.event

import java.time.LocalDateTime
import java.util.UUID

data class DispensingCompletedEvent(
    val eventId: String = UUID.randomUUID().toString(),
    val eventType: String = "DispensingCompleted",
    val correlationId: String,
    val occurredAt: LocalDateTime = LocalDateTime.now(),
    val dispensingId: Long,
    val userId: Long,
    val pharmacyId: Long,
)
