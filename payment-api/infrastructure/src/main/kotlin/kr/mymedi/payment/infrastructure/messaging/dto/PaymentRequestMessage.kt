package kr.mymedi.payment.infrastructure.messaging.dto

import java.math.BigDecimal

data class PaymentRequestMessage(
    val correlationId: String,
    val userId: Long,
    val amount: BigDecimal,
    val referenceType: String,
    val referenceId: Long,
)
