package kr.mymedi.payment.infrastructure.persistence.repository

import kr.mymedi.payment.infrastructure.persistence.entity.PaymentEntity
import org.springframework.data.jpa.repository.JpaRepository

interface PaymentJpaRepository : JpaRepository<PaymentEntity, Long>
