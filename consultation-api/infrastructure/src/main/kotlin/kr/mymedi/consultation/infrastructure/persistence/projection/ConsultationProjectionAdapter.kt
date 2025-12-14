package kr.mymedi.consultation.infrastructure.persistence.projection

import com.linecorp.kotlinjdsl.dsl.jpql.jpql
import com.linecorp.kotlinjdsl.render.jpql.JpqlRenderContext
import com.linecorp.kotlinjdsl.support.spring.data.jpa.extension.createQuery
import jakarta.persistence.EntityManager
import kr.mymedi.consultation.application.port.outbound.ConsultationProjection
import kr.mymedi.consultation.domain.Consultation
import kr.mymedi.consultation.domain.ConsultationStatus
import kr.mymedi.consultation.infrastructure.persistence.entity.ConsultationEntity
import org.springframework.stereotype.Repository

@Repository
class ConsultationProjectionAdapter(
    private val entityManager: EntityManager,
    private val jpqlRenderContext: JpqlRenderContext,
) : ConsultationProjection {
    override fun findByUserId(userId: Long): List<Consultation> {
        val query =
            jpql {
                select(entity(ConsultationEntity::class))
                    .from(entity(ConsultationEntity::class))
                    .where(path(ConsultationEntity::userId).eq(userId))
                    .orderBy(path(ConsultationEntity::createdAt).desc())
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .map { it.toDomain() }
    }

    override fun findByDoctorId(doctorId: Long): List<Consultation> {
        val query =
            jpql {
                select(entity(ConsultationEntity::class))
                    .from(entity(ConsultationEntity::class))
                    .where(path(ConsultationEntity::doctorId).eq(doctorId))
                    .orderBy(path(ConsultationEntity::createdAt).desc())
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .map { it.toDomain() }
    }

    override fun findByStatus(status: ConsultationStatus): List<Consultation> {
        val query =
            jpql {
                select(entity(ConsultationEntity::class))
                    .from(entity(ConsultationEntity::class))
                    .where(path(ConsultationEntity::status).eq(status))
                    .orderBy(path(ConsultationEntity::createdAt).desc())
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .map { it.toDomain() }
    }
}
