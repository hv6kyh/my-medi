package kr.mymedi.consultation.infrastructure.persistence.repository

import kr.mymedi.consultation.application.port.outbound.ConsultationRepository
import kr.mymedi.consultation.domain.Consultation
import kr.mymedi.consultation.infrastructure.persistence.entity.ConsultationEntity
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository

@Repository
class ConsultationRepositoryAdapter(
    private val consultationJpaRepository: ConsultationJpaRepository,
) : ConsultationRepository {
    override fun save(consultation: Consultation): Consultation {
        val entity = ConsultationEntity.from(consultation)
        val saved = consultationJpaRepository.save(entity)
        return saved.toDomain()
    }

    override fun findById(id: Long): Consultation? {
        return consultationJpaRepository.findByIdOrNull(id)?.toDomain()
    }

    override fun deleteById(id: Long) {
        consultationJpaRepository.deleteById(id)
    }
}
