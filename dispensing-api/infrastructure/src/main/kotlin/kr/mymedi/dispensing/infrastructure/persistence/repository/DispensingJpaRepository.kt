package kr.mymedi.dispensing.infrastructure.persistence.repository

import kr.mymedi.dispensing.infrastructure.persistence.entity.DispensingEntity
import org.springframework.data.jpa.repository.JpaRepository

interface DispensingJpaRepository : JpaRepository<DispensingEntity, Long>
