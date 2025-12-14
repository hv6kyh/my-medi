package kr.mymedi.consultation.application.port.outbound

import kr.mymedi.consultation.domain.Consultation
import kr.mymedi.consultation.domain.ConsultationStatus

interface ConsultationProjection {
    fun findByUserId(userId: Long): List<Consultation>

    fun findByDoctorId(doctorId: Long): List<Consultation>

    fun findByStatus(status: ConsultationStatus): List<Consultation>
}
