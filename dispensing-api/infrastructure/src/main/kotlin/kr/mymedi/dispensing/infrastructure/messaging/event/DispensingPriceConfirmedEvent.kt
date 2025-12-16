package kr.mymedi.dispensing.infrastructure.messaging.event

import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.UUID

data class DispensingPriceConfirmedEvent(
    val eventId: String = UUID.randomUUID().toString(),
    val eventType: String = "DispensingPriceConfirmed",
    val correlationId: String,
    val occurredAt: LocalDateTime = LocalDateTime.now(),
    val dispensingId: Long,
    val userId: Long,
    val dispensingFee: BigDecimal,
    val referenceType: String = "DISPENSING_FEE",
    val referenceId: Long,
    val amount: BigDecimal,
)
