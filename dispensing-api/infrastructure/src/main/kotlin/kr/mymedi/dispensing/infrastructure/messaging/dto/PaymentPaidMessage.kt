package kr.mymedi.dispensing.infrastructure.messaging.dto

import java.math.BigDecimal

data class PaymentPaidMessage(
    val correlationId: String,
    val paymentId: Long,
    val userId: Long,
    val amount: BigDecimal,
    val referenceType: String,
    val referenceId: Long,
)
