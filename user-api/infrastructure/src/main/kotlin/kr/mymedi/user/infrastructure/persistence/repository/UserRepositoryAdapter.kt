package kr.mymedi.user.infrastructure.persistence.repository

import kr.mymedi.user.application.port.outbound.UserRepository
import kr.mymedi.user.domain.User
import kr.mymedi.user.infrastructure.persistence.entity.UserEntity
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository

@Repository
class UserRepositoryAdapter(
    private val userJpaRepository: UserJpaRepository,
) : UserRepository {
    override fun save(user: User): User {
        val entity = UserEntity.from(user)
        val saved = userJpaRepository.save(entity)
        return saved.toDomain()
    }

    override fun findById(id: Long): User? {
        return userJpaRepository.findByIdOrNull(id)?.toDomain()
    }

    override fun existsByEmail(email: String): Boolean {
        return userJpaRepository.existsByEmail(email)
    }

    override fun deleteById(id: Long) {
        userJpaRepository.deleteById(id)
    }
}
