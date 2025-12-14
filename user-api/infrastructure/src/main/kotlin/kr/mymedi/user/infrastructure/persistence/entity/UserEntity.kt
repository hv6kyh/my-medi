package kr.mymedi.user.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import kr.mymedi.user.domain.Gender
import kr.mymedi.user.domain.User
import kr.mymedi.user.domain.UserStatus
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "users")
class UserEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    @Column(nullable = false, unique = true)
    val email: String,
    @Column(nullable = false)
    val name: String,
    @Column(nullable = false)
    val phoneNumber: String,
    val birthDate: LocalDate? = null,
    @Enumerated(EnumType.STRING)
    val gender: Gender? = null,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: UserStatus,
    @Column(nullable = false, updatable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    @Column(nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun toDomain(): User {
        return User(
            id = id,
            email = email,
            name = name,
            phoneNumber = phoneNumber,
            birthDate = birthDate,
            gender = gender,
            status = status,
            createdAt = createdAt,
            updatedAt = updatedAt,
        )
    }

    companion object {
        fun from(domain: User): UserEntity {
            return UserEntity(
                id = domain.id,
                email = domain.email,
                name = domain.name,
                phoneNumber = domain.phoneNumber,
                birthDate = domain.birthDate,
                gender = domain.gender,
                status = domain.status,
                createdAt = domain.createdAt,
                updatedAt = domain.updatedAt,
            )
        }
    }
}
