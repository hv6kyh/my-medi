package kr.mymedi.user.application.port.outbound

import kr.mymedi.user.domain.User
import kr.mymedi.user.domain.UserStatus

interface UserProjection {
    fun findByEmail(email: String): User?

    fun findByPhoneNumber(phoneNumber: String): User?

    fun findByStatus(status: UserStatus): List<User>
}
