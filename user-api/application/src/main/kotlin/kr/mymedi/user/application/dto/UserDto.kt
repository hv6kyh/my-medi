package kr.mymedi.user.application.dto

import kr.mymedi.user.domain.Gender
import kr.mymedi.user.domain.User
import kr.mymedi.user.domain.UserStatus
import java.time.LocalDate
import java.time.LocalDateTime

data class UserDto(
    val id: Long,
    val email: String,
    val name: String,
    val phoneNumber: String,
    val birthDate: LocalDate?,
    val gender: Gender?,
    val status: UserStatus,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
) {
    companion object {
        fun from(user: User): UserDto {
            return UserDto(
                id = user.id!!,
                email = user.email,
                name = user.name,
                phoneNumber = user.phoneNumber,
                birthDate = user.birthDate,
                gender = user.gender,
                status = user.status,
                createdAt = user.createdAt,
                updatedAt = user.updatedAt,
            )
        }
    }
}

data class UserCreateDto(
    val email: String,
    val name: String,
    val phoneNumber: String,
    val birthDate: LocalDate?,
    val gender: Gender?,
)

data class UserUpdateDto(
    val name: String?,
    val phoneNumber: String?,
    val birthDate: LocalDate?,
    val gender: Gender?,
)
