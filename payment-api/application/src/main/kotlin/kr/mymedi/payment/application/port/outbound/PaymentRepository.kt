package kr.mymedi.payment.application.port.outbound

import kr.mymedi.payment.domain.Payment

interface PaymentRepository {
    fun save(payment: Payment): Payment

    fun findById(id: Long): Payment?

    fun deleteById(id: Long)
}
