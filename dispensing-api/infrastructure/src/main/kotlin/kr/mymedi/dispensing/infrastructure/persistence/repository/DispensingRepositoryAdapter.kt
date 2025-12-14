package kr.mymedi.dispensing.infrastructure.persistence.repository

import kr.mymedi.dispensing.application.port.outbound.DispensingRepository
import kr.mymedi.dispensing.domain.Dispensing
import kr.mymedi.dispensing.infrastructure.persistence.entity.DispensingEntity
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository

@Repository
class DispensingRepositoryAdapter(
    private val dispensingJpaRepository: DispensingJpaRepository,
) : DispensingRepository {
    override fun save(dispensing: Dispensing): Dispensing {
        val entity = DispensingEntity.from(dispensing)
        val saved = dispensingJpaRepository.save(entity)
        return saved.toDomain()
    }

    override fun findById(id: Long): Dispensing? {
        return dispensingJpaRepository.findByIdOrNull(id)?.toDomain()
    }

    override fun deleteById(id: Long) {
        dispensingJpaRepository.deleteById(id)
    }
}
