package kr.mymedi.user.application

import kr.mymedi.common.exception.BusinessException
import kr.mymedi.common.exception.ErrorCode
import kr.mymedi.user.application.dto.UserCreateDto
import kr.mymedi.user.application.dto.UserDto
import kr.mymedi.user.application.dto.UserUpdateDto
import kr.mymedi.user.application.port.inbound.CreateUserUseCase
import kr.mymedi.user.application.port.inbound.GetUserUseCase
import kr.mymedi.user.application.port.inbound.UpdateUserUseCase
import kr.mymedi.user.application.port.outbound.UserProjection
import kr.mymedi.user.application.port.outbound.UserRepository
import kr.mymedi.user.domain.User
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class UserService(
    private val userRepository: UserRepository,
    private val userProjection: UserProjection,
) : CreateUserUseCase,
    GetUserUseCase,
    UpdateUserUseCase {
    override fun getUser(id: Long): UserDto {
        val user =
            userRepository.findById(id)
                ?: throw BusinessException(ErrorCode.USER_NOT_FOUND)
        return UserDto.from(user)
    }

    override fun getUserByEmail(email: String): UserDto? {
        val user = userProjection.findByEmail(email)
        return user?.let { UserDto.from(it) }
    }

    @Transactional
    override fun createUser(dto: UserCreateDto): UserDto {
        if (userRepository.existsByEmail(dto.email)) {
            throw BusinessException(ErrorCode.USER_ALREADY_EXISTS)
        }
        val user =
            User(
                email = dto.email,
                name = dto.name,
                phoneNumber = dto.phoneNumber,
                birthDate = dto.birthDate,
                gender = dto.gender,
            )
        val saved = userRepository.save(user)
        return UserDto.from(saved)
    }

    @Transactional
    override fun updateUser(
        id: Long,
        dto: UserUpdateDto,
    ): UserDto {
        val user =
            userRepository.findById(id)
                ?: throw BusinessException(ErrorCode.USER_NOT_FOUND)
        val updated =
            user.updateProfile(
                name = dto.name,
                phoneNumber = dto.phoneNumber,
                birthDate = dto.birthDate,
                gender = dto.gender,
            )
        val saved = userRepository.save(updated)
        return UserDto.from(saved)
    }

    @Transactional
    override fun deactivateUser(id: Long): UserDto {
        val user =
            userRepository.findById(id)
                ?: throw BusinessException(ErrorCode.USER_NOT_FOUND)
        val deactivated = user.deactivate()
        val saved = userRepository.save(deactivated)
        return UserDto.from(saved)
    }

    @Transactional
    override fun withdrawUser(id: Long): UserDto {
        val user =
            userRepository.findById(id)
                ?: throw BusinessException(ErrorCode.USER_NOT_FOUND)
        val withdrawn = user.withdraw()
        val saved = userRepository.save(withdrawn)
        return UserDto.from(saved)
    }
}
