package kr.mymedi.payment.application.port.inbound

import kr.mymedi.payment.application.dto.PaymentDto

interface UpdatePaymentUseCase {
    fun completePayment(id: Long): PaymentDto

    fun cancelPayment(id: Long): PaymentDto

    fun refundPayment(id: Long): PaymentDto
}
