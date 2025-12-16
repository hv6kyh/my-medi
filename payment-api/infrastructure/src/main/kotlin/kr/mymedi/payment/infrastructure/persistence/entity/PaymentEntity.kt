package kr.mymedi.payment.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import kr.mymedi.payment.domain.Payment
import kr.mymedi.payment.domain.PaymentMethod
import kr.mymedi.payment.domain.PaymentReferenceType
import kr.mymedi.payment.domain.PaymentStatus
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "payments")
class PaymentEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    @Column(nullable = false)
    val userId: Long,
    @Column(nullable = false, precision = 10, scale = 2)
    val amount: BigDecimal,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val referenceType: PaymentReferenceType,
    @Column(nullable = false)
    val referenceId: Long,
    @Column(nullable = false)
    val correlationId: String,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: PaymentStatus,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val paymentMethod: PaymentMethod,
    val paidAt: LocalDateTime? = null,
    @Column(nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    @Column(nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun toDomain(): Payment {
        return Payment(
            id = id,
            userId = userId,
            amount = amount,
            referenceType = referenceType,
            referenceId = referenceId,
            correlationId = correlationId,
            status = status,
            paymentMethod = paymentMethod,
            paidAt = paidAt,
            createdAt = createdAt,
            updatedAt = updatedAt,
        )
    }

    companion object {
        fun from(domain: Payment): PaymentEntity {
            return PaymentEntity(
                id = domain.id,
                userId = domain.userId,
                amount = domain.amount,
                referenceType = domain.referenceType,
                referenceId = domain.referenceId,
                correlationId = domain.correlationId,
                status = domain.status,
                paymentMethod = domain.paymentMethod,
                paidAt = domain.paidAt,
                createdAt = domain.createdAt,
                updatedAt = domain.updatedAt,
            )
        }
    }
}
