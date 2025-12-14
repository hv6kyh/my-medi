package kr.mymedi.user.infrastructure.persistence.projection

import com.linecorp.kotlinjdsl.dsl.jpql.jpql
import com.linecorp.kotlinjdsl.render.jpql.JpqlRenderContext
import com.linecorp.kotlinjdsl.support.spring.data.jpa.extension.createQuery
import jakarta.persistence.EntityManager
import kr.mymedi.user.application.port.outbound.UserProjection
import kr.mymedi.user.domain.User
import kr.mymedi.user.domain.UserStatus
import kr.mymedi.user.infrastructure.persistence.entity.UserEntity
import org.springframework.stereotype.Repository

@Repository
class UserProjectionAdapter(
    private val entityManager: EntityManager,
    private val jpqlRenderContext: JpqlRenderContext,
) : UserProjection {
    override fun findByEmail(email: String): User? {
        val query =
            jpql {
                select(entity(UserEntity::class))
                    .from(entity(UserEntity::class))
                    .where(path(UserEntity::email).eq(email))
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .firstOrNull()
            ?.toDomain()
    }

    override fun findByPhoneNumber(phoneNumber: String): User? {
        val query =
            jpql {
                select(entity(UserEntity::class))
                    .from(entity(UserEntity::class))
                    .where(path(UserEntity::phoneNumber).eq(phoneNumber))
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .firstOrNull()
            ?.toDomain()
    }

    override fun findByStatus(status: UserStatus): List<User> {
        val query =
            jpql {
                select(entity(UserEntity::class))
                    .from(entity(UserEntity::class))
                    .where(path(UserEntity::status).eq(status))
                    .orderBy(path(UserEntity::createdAt).desc())
            }
        return entityManager.createQuery(query, jpqlRenderContext)
            .resultList
            .map { it.toDomain() }
    }
}
