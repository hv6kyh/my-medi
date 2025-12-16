package kr.mymedi.payment.infrastructure.persistence.projection

import com.linecorp.kotlinjdsl.dsl.jpql.jpql
import com.linecorp.kotlinjdsl.render.jpql.JpqlRenderContext
import com.linecorp.kotlinjdsl.support.spring.data.jpa.extension.createQuery
import jakarta.persistence.EntityManager
import kr.mymedi.payment.application.port.outbound.PaymentProjection
import kr.mymedi.payment.domain.Payment
import kr.mymedi.payment.domain.PaymentReferenceType
import kr.mymedi.payment.domain.PaymentStatus
import kr.mymedi.payment.infrastructure.persistence.entity.PaymentEntity
import org.springframework.stereotype.Repository

@Repository
class PaymentProjectionAdapter(
    private val entityManager: EntityManager,
    private val jpqlRenderContext: JpqlRenderContext,
) : PaymentProjection {
    override fun findByReference(referenceType: PaymentReferenceType, referenceId: Long): Payment? {
        val query =
            jpql {
                select(entity(PaymentEntity::class))
                    .from(entity(PaymentEntity::class))
                    .where(
                        path(PaymentEntity::referenceType).eq(referenceType)
                            .and(path(PaymentEntity::referenceId).eq(referenceId))
                    )
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .firstOrNull()
            ?.toDomain()
    }

    override fun findByUserId(userId: Long): List<Payment> {
        val query =
            jpql {
                select(entity(PaymentEntity::class))
                    .from(entity(PaymentEntity::class))
                    .where(path(PaymentEntity::userId).eq(userId))
                    .orderBy(path(PaymentEntity::createdAt).desc())
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .map { it.toDomain() }
    }

    override fun findByStatus(status: PaymentStatus): List<Payment> {
        val query =
            jpql {
                select(entity(PaymentEntity::class))
                    .from(entity(PaymentEntity::class))
                    .where(path(PaymentEntity::status).eq(status))
                    .orderBy(path(PaymentEntity::createdAt).desc())
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .map { it.toDomain() }
    }
}
