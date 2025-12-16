package kr.mymedi.payment.application.port.inbound

import kr.mymedi.payment.application.dto.PaymentDto
import kr.mymedi.payment.domain.PaymentReferenceType
import java.math.BigDecimal

interface ProcessPaymentUseCase {
    fun processPayment(
        userId: Long,
        amount: BigDecimal,
        referenceType: PaymentReferenceType,
        referenceId: Long,
        correlationId: String,
    ): PaymentDto
}
