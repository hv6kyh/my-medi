package kr.mymedi.payment.application.dto

import kr.mymedi.payment.domain.Payment
import kr.mymedi.payment.domain.PaymentMethod
import kr.mymedi.payment.domain.PaymentReferenceType
import kr.mymedi.payment.domain.PaymentStatus
import java.math.BigDecimal
import java.time.LocalDateTime

data class PaymentDto(
    val id: Long,
    val userId: Long,
    val amount: BigDecimal,
    val referenceType: PaymentReferenceType,
    val referenceId: Long,
    val correlationId: String,
    val status: PaymentStatus,
    val paymentMethod: PaymentMethod,
    val paidAt: LocalDateTime?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
) {
    companion object {
        fun from(payment: Payment): PaymentDto {
            return PaymentDto(
                id = payment.id!!,
                userId = payment.userId,
                amount = payment.amount,
                referenceType = payment.referenceType,
                referenceId = payment.referenceId,
                correlationId = payment.correlationId,
                status = payment.status,
                paymentMethod = payment.paymentMethod,
                paidAt = payment.paidAt,
                createdAt = payment.createdAt,
                updatedAt = payment.updatedAt,
            )
        }
    }
}
