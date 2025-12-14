package kr.mymedi.delivery.infrastructure.persistence.repository

import kr.mymedi.delivery.infrastructure.persistence.entity.DeliveryEntity
import org.springframework.data.jpa.repository.JpaRepository

interface DeliveryJpaRepository : JpaRepository<DeliveryEntity, Long>
