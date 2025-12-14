package kr.mymedi.user.application.port.inbound

import kr.mymedi.user.application.dto.UserCreateDto
import kr.mymedi.user.application.dto.UserDto

interface CreateUserUseCase {
    fun createUser(dto: UserCreateDto): UserDto
}
