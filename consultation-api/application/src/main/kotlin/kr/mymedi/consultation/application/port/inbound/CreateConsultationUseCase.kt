package kr.mymedi.consultation.application.port.inbound

import kr.mymedi.consultation.application.dto.ConsultationCreateDto
import kr.mymedi.consultation.application.dto.ConsultationDto

interface CreateConsultationUseCase {
    fun createConsultation(dto: ConsultationCreateDto): ConsultationDto
}
