package kr.mymedi.user.domain

import java.time.LocalDate
import java.time.LocalDateTime

data class User(
    val id: Long? = null,
    val email: String,
    val name: String,
    val phoneNumber: String,
    val birthDate: LocalDate?,
    val gender: Gender?,
    val status: UserStatus = UserStatus.ACTIVE,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun updateProfile(
        name: String? = null,
        phoneNumber: String? = null,
        birthDate: LocalDate? = null,
        gender: Gender? = null,
    ): User {
        return copy(
            name = name ?: this.name,
            phoneNumber = phoneNumber ?: this.phoneNumber,
            birthDate = birthDate ?: this.birthDate,
            gender = gender ?: this.gender,
            updatedAt = LocalDateTime.now(),
        )
    }

    fun deactivate(): User {
        require(status == UserStatus.ACTIVE) {
            "Cannot deactivate user that is not active"
        }
        return copy(
            status = UserStatus.INACTIVE,
            updatedAt = LocalDateTime.now(),
        )
    }

    fun activate(): User {
        require(status == UserStatus.INACTIVE) {
            "Cannot activate user that is not inactive"
        }
        return copy(
            status = UserStatus.ACTIVE,
            updatedAt = LocalDateTime.now(),
        )
    }

    fun withdraw(): User {
        return copy(
            status = UserStatus.WITHDRAWN,
            updatedAt = LocalDateTime.now(),
        )
    }
}

enum class UserStatus {
    ACTIVE,
    INACTIVE,
    WITHDRAWN,
}

enum class Gender {
    MALE,
    FEMALE,
    OTHER,
}
