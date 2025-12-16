package kr.mymedi.payment.infrastructure.messaging.event

import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.UUID

data class PaymentPaidEvent(
    val eventId: String = UUID.randomUUID().toString(),
    val eventType: String = "PaymentPaid",
    val correlationId: String,
    val occurredAt: LocalDateTime = LocalDateTime.now(),
    val paymentId: Long,
    val userId: Long,
    val amount: BigDecimal,
    val referenceType: String,
    val referenceId: Long,
)
