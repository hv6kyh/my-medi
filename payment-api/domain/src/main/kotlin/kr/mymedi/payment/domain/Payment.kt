package kr.mymedi.payment.domain

import java.math.BigDecimal
import java.time.LocalDateTime

data class Payment(
    val id: Long? = null,
    val consultationId: Long,
    val userId: Long,
    val amount: BigDecimal,
    val status: PaymentStatus = PaymentStatus.PENDING,
    val paymentMethod: PaymentMethod,
    val paidAt: LocalDateTime? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun complete(): Payment {
        require(status == PaymentStatus.PENDING) {
            "Cannot complete payment that is not pending"
        }
        return copy(
            status = PaymentStatus.COMPLETED,
            paidAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now(),
        )
    }

    fun cancel(): Payment {
        require(status in listOf(PaymentStatus.PENDING, PaymentStatus.COMPLETED)) {
            "Cannot cancel payment that is already cancelled or refunded"
        }
        return copy(
            status = PaymentStatus.CANCELLED,
            updatedAt = LocalDateTime.now(),
        )
    }

    fun refund(): Payment {
        require(status == PaymentStatus.COMPLETED) {
            "Cannot refund payment that is not completed"
        }
        return copy(
            status = PaymentStatus.REFUNDED,
            updatedAt = LocalDateTime.now(),
        )
    }
}

enum class PaymentStatus {
    PENDING,
    COMPLETED,
    CANCELLED,
    REFUNDED,
}

enum class PaymentMethod {
    CREDIT_CARD,
    BANK_TRANSFER,
    MOBILE_PAYMENT,
}
