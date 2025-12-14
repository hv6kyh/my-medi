package kr.mymedi.payment.application.port.inbound

import kr.mymedi.payment.application.dto.PaymentCreateDto
import kr.mymedi.payment.application.dto.PaymentDto

interface CreatePaymentUseCase {
    fun createPayment(dto: PaymentCreateDto): PaymentDto
}
