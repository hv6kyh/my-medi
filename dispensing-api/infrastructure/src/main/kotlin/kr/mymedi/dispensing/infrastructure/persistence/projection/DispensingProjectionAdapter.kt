package kr.mymedi.dispensing.infrastructure.persistence.projection

import com.linecorp.kotlinjdsl.dsl.jpql.jpql
import com.linecorp.kotlinjdsl.render.jpql.JpqlRenderContext
import com.linecorp.kotlinjdsl.support.spring.data.jpa.extension.createQuery
import jakarta.persistence.EntityManager
import kr.mymedi.dispensing.application.port.outbound.DispensingProjection
import kr.mymedi.dispensing.domain.Dispensing
import kr.mymedi.dispensing.domain.DispensingStatus
import kr.mymedi.dispensing.infrastructure.persistence.entity.DispensingEntity
import org.springframework.stereotype.Repository

@Repository
class DispensingProjectionAdapter(
    private val entityManager: EntityManager,
    private val jpqlRenderContext: JpqlRenderContext,
) : DispensingProjection {
    override fun findByConsultationId(consultationId: Long): Dispensing? {
        val query =
            jpql {
                select(entity(DispensingEntity::class))
                    .from(entity(DispensingEntity::class))
                    .where(path(DispensingEntity::consultationId).eq(consultationId))
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .firstOrNull()
            ?.toDomain()
    }

    override fun findByPharmacyId(pharmacyId: Long): List<Dispensing> {
        val query =
            jpql {
                select(entity(DispensingEntity::class))
                    .from(entity(DispensingEntity::class))
                    .where(path(DispensingEntity::pharmacyId).eq(pharmacyId))
                    .orderBy(path(DispensingEntity::createdAt).desc())
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .map { it.toDomain() }
    }

    override fun findByStatus(status: DispensingStatus): List<Dispensing> {
        val query =
            jpql {
                select(entity(DispensingEntity::class))
                    .from(entity(DispensingEntity::class))
                    .where(path(DispensingEntity::status).eq(status))
                    .orderBy(path(DispensingEntity::createdAt).desc())
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .map { it.toDomain() }
    }
}
