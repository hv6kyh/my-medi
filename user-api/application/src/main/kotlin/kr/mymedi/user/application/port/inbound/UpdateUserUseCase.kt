package kr.mymedi.user.application.port.inbound

import kr.mymedi.user.application.dto.UserDto
import kr.mymedi.user.application.dto.UserUpdateDto

interface UpdateUserUseCase {
    fun updateUser(
        id: Long,
        dto: UserUpdateDto,
    ): UserDto

    fun deactivateUser(id: Long): UserDto

    fun withdrawUser(id: Long): UserDto
}
