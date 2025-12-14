package kr.mymedi.delivery.infrastructure.persistence.projection

import com.linecorp.kotlinjdsl.dsl.jpql.jpql
import com.linecorp.kotlinjdsl.render.jpql.JpqlRenderContext
import com.linecorp.kotlinjdsl.support.spring.data.jpa.extension.createQuery
import jakarta.persistence.EntityManager
import kr.mymedi.delivery.application.port.outbound.DeliveryProjection
import kr.mymedi.delivery.domain.Delivery
import kr.mymedi.delivery.domain.DeliveryStatus
import kr.mymedi.delivery.infrastructure.persistence.entity.DeliveryEntity
import org.springframework.stereotype.Repository

@Repository
class DeliveryProjectionAdapter(
    private val entityManager: EntityManager,
    private val jpqlRenderContext: JpqlRenderContext,
) : DeliveryProjection {
    override fun findByDispensingId(dispensingId: Long): Delivery? {
        val query =
            jpql {
                select(entity(DeliveryEntity::class))
                    .from(entity(DeliveryEntity::class))
                    .where(path(DeliveryEntity::dispensingId).eq(dispensingId))
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .firstOrNull()
            ?.toDomain()
    }

    override fun findByUserId(userId: Long): List<Delivery> {
        val query =
            jpql {
                select(entity(DeliveryEntity::class))
                    .from(entity(DeliveryEntity::class))
                    .where(path(DeliveryEntity::userId).eq(userId))
                    .orderBy(path(DeliveryEntity::createdAt).desc())
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .map { it.toDomain() }
    }

    override fun findByTrackingNumber(trackingNumber: String): Delivery? {
        val query =
            jpql {
                select(entity(DeliveryEntity::class))
                    .from(entity(DeliveryEntity::class))
                    .where(path(DeliveryEntity::trackingNumber).eq(trackingNumber))
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .firstOrNull()
            ?.toDomain()
    }

    override fun findByStatus(status: DeliveryStatus): List<Delivery> {
        val query =
            jpql {
                select(entity(DeliveryEntity::class))
                    .from(entity(DeliveryEntity::class))
                    .where(path(DeliveryEntity::status).eq(status))
                    .orderBy(path(DeliveryEntity::createdAt).desc())
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .map { it.toDomain() }
    }
}
