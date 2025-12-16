package kr.mymedi.payment.application.port.outbound

import kr.mymedi.payment.domain.PaymentReferenceType
import java.math.BigDecimal

interface PaymentEventPublisher {
    fun publishPaid(
        paymentId: Long,
        userId: Long,
        amount: BigDecimal,
        referenceType: PaymentReferenceType,
        referenceId: Long,
        correlationId: String,
    )
}
