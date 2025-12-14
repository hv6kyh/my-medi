package kr.mymedi.user.application.port.inbound

import kr.mymedi.user.application.dto.UserDto

interface GetUserUseCase {
    fun getUser(id: Long): UserDto

    fun getUserByEmail(email: String): UserDto?
}
