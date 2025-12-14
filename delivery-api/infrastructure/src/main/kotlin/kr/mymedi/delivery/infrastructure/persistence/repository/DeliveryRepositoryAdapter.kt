package kr.mymedi.delivery.infrastructure.persistence.repository

import kr.mymedi.delivery.application.port.outbound.DeliveryRepository
import kr.mymedi.delivery.domain.Delivery
import kr.mymedi.delivery.infrastructure.persistence.entity.DeliveryEntity
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository

@Repository
class DeliveryRepositoryAdapter(
    private val deliveryJpaRepository: DeliveryJpaRepository,
) : DeliveryRepository {
    override fun save(delivery: Delivery): Delivery {
        val entity = DeliveryEntity.from(delivery)
        val saved = deliveryJpaRepository.save(entity)
        return saved.toDomain()
    }

    override fun findById(id: Long): Delivery? {
        return deliveryJpaRepository.findByIdOrNull(id)?.toDomain()
    }

    override fun deleteById(id: Long) {
        deliveryJpaRepository.deleteById(id)
    }
}
