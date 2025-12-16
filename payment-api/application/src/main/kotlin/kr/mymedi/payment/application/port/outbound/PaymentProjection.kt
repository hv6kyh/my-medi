package kr.mymedi.payment.application.port.outbound

import kr.mymedi.payment.domain.Payment
import kr.mymedi.payment.domain.PaymentReferenceType
import kr.mymedi.payment.domain.PaymentStatus

interface PaymentProjection {
    fun findByReference(referenceType: PaymentReferenceType, referenceId: Long): Payment?

    fun findByUserId(userId: Long): List<Payment>

    fun findByStatus(status: PaymentStatus): List<Payment>
}
