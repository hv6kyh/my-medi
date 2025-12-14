package kr.mymedi.payment.application.port.outbound

import kr.mymedi.payment.domain.Payment
import kr.mymedi.payment.domain.PaymentStatus

interface PaymentProjection {
    fun findByConsultationId(consultationId: Long): Payment?

    fun findByUserId(userId: Long): List<Payment>

    fun findByStatus(status: PaymentStatus): List<Payment>
}
