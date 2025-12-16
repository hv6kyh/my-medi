package kr.mymedi.consultation.application

import kr.mymedi.common.exception.BusinessException
import kr.mymedi.common.exception.ErrorCode
import kr.mymedi.consultation.application.dto.ConsultationCreateDto
import kr.mymedi.consultation.application.dto.ConsultationDto
import kr.mymedi.consultation.application.port.inbound.CreateConsultationUseCase
import kr.mymedi.consultation.application.port.inbound.GetConsultationUseCase
import kr.mymedi.consultation.application.port.inbound.UpdateConsultationUseCase
import kr.mymedi.consultation.application.port.outbound.ConsultationEventPublisher
import kr.mymedi.consultation.application.port.outbound.ConsultationProjection
import kr.mymedi.consultation.application.port.outbound.ConsultationRepository
import kr.mymedi.consultation.domain.Consultation
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class ConsultationService(
    private val consultationRepository: ConsultationRepository,
    private val consultationProjection: ConsultationProjection,
    private val consultationEventPublisher: ConsultationEventPublisher,
) : CreateConsultationUseCase,
    GetConsultationUseCase,
    UpdateConsultationUseCase {
    override fun getConsultation(id: Long): ConsultationDto {
        val consultation =
            consultationRepository.findById(id)
                ?: throw BusinessException(ErrorCode.CONSULTATION_NOT_FOUND)
        return ConsultationDto.from(consultation)
    }

    override fun getConsultationsByUserId(userId: Long): List<ConsultationDto> {
        return consultationProjection.findByUserId(userId)
            .map { ConsultationDto.from(it) }
    }

    @Transactional
    override fun createConsultation(dto: ConsultationCreateDto): ConsultationDto {
        val consultation =
            Consultation(
                userId = dto.userId,
                doctorId = dto.doctorId,
                symptom = dto.symptom,
                consultationFee = dto.consultationFee,
                scheduledAt = dto.scheduledAt,
            )
        val saved = consultationRepository.save(consultation)
        return ConsultationDto.from(saved)
    }

    @Transactional
    override fun startConsultation(id: Long): ConsultationDto {
        val consultation =
            consultationRepository.findById(id)
                ?: throw BusinessException(ErrorCode.CONSULTATION_NOT_FOUND)
        val started = consultation.start()
        val saved = consultationRepository.save(started)
        return ConsultationDto.from(saved)
    }

    @Transactional
    override fun completeConsultation(id: Long, prescription: String): ConsultationDto {
        val consultation =
            consultationRepository.findById(id)
                ?: throw BusinessException(ErrorCode.CONSULTATION_NOT_FOUND)
        val completed = consultation.complete().copy(prescription = prescription)
        val saved = consultationRepository.save(completed)

        consultationEventPublisher.publishConsultationCompleted(
            consultationId = saved.id!!,
            userId = saved.userId,
            doctorId = saved.doctorId,
            consultationFee = saved.consultationFee,
            prescription = saved.prescription ?: "",
            correlationId = saved.id.toString(),
        )

        return ConsultationDto.from(saved)
    }

    @Transactional
    override fun cancelConsultation(id: Long): ConsultationDto {
        val consultation =
            consultationRepository.findById(id)
                ?: throw BusinessException(ErrorCode.CONSULTATION_NOT_FOUND)
        val cancelled = consultation.cancel()
        val saved = consultationRepository.save(cancelled)
        return ConsultationDto.from(saved)
    }
}
