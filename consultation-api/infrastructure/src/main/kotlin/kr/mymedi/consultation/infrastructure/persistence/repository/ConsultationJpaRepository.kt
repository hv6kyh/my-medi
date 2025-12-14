package kr.mymedi.consultation.infrastructure.persistence.repository

import kr.mymedi.consultation.infrastructure.persistence.entity.ConsultationEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ConsultationJpaRepository : JpaRepository<ConsultationEntity, Long>
