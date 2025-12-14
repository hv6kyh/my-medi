package kr.mymedi.payment.application.port.inbound

import kr.mymedi.payment.application.dto.PaymentDto

interface GetPaymentUseCase {
    fun getPayment(id: Long): PaymentDto

    fun getPaymentByConsultationId(consultationId: Long): PaymentDto?
}
