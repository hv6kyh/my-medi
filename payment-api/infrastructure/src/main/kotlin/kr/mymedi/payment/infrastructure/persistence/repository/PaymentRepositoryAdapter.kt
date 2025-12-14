package kr.mymedi.payment.infrastructure.persistence.repository

import kr.mymedi.payment.application.port.outbound.PaymentRepository
import kr.mymedi.payment.domain.Payment
import kr.mymedi.payment.infrastructure.persistence.entity.PaymentEntity
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository

@Repository
class PaymentRepositoryAdapter(
    private val paymentJpaRepository: PaymentJpaRepository,
) : PaymentRepository {
    override fun save(payment: Payment): Payment {
        val entity = PaymentEntity.from(payment)
        val saved = paymentJpaRepository.save(entity)
        return saved.toDomain()
    }

    override fun findById(id: Long): Payment? {
        return paymentJpaRepository.findByIdOrNull(id)?.toDomain()
    }

    override fun deleteById(id: Long) {
        paymentJpaRepository.deleteById(id)
    }
}
