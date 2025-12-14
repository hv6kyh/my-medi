package kr.mymedi.user.application.port.outbound

import kr.mymedi.user.domain.User

interface UserRepository {
    fun save(user: User): User

    fun findById(id: Long): User?

    fun existsByEmail(email: String): Boolean

    fun deleteById(id: Long)
}
