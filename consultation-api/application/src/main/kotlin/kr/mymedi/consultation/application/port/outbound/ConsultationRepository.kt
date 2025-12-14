package kr.mymedi.consultation.application.port.outbound

import kr.mymedi.consultation.domain.Consultation

interface ConsultationRepository {
    fun save(consultation: Consultation): Consultation

    fun findById(id: Long): Consultation?

    fun deleteById(id: Long)
}
