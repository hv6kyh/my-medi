package kr.mymedi.consultation.application.port.inbound

import kr.mymedi.consultation.application.dto.ConsultationDto

interface GetConsultationUseCase {
    fun getConsultation(id: Long): ConsultationDto

    fun getConsultationsByUserId(userId: Long): List<ConsultationDto>
}
