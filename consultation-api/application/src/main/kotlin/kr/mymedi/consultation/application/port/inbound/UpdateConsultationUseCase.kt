package kr.mymedi.consultation.application.port.inbound

import kr.mymedi.consultation.application.dto.ConsultationDto

interface UpdateConsultationUseCase {
    fun startConsultation(id: Long): ConsultationDto

    fun completeConsultation(id: Long, prescription: String): ConsultationDto

    fun cancelConsultation(id: Long): ConsultationDto
}
