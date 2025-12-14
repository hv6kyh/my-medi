package kr.mymedi.payment.application.dto

import kr.mymedi.payment.domain.Payment
import kr.mymedi.payment.domain.PaymentMethod
import kr.mymedi.payment.domain.PaymentStatus
import java.math.BigDecimal
import java.time.LocalDateTime

data class PaymentDto(
    val id: Long,
    val consultationId: Long,
    val userId: Long,
    val amount: BigDecimal,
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
                consultationId = payment.consultationId,
                userId = payment.userId,
                amount = payment.amount,
                status = payment.status,
                paymentMethod = payment.paymentMethod,
                paidAt = payment.paidAt,
                createdAt = payment.createdAt,
                updatedAt = payment.updatedAt,
            )
        }
    }
}

data class PaymentCreateDto(
    val consultationId: Long,
    val userId: Long,
    val amount: BigDecimal,
    val paymentMethod: PaymentMethod,
)
