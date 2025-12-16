package kr.mymedi.dispensing.application

import kr.mymedi.common.exception.BusinessException
import kr.mymedi.common.exception.ErrorCode
import kr.mymedi.dispensing.application.port.inbound.CreateDispensingUseCase
import kr.mymedi.dispensing.application.port.inbound.DispensingCreateCommand
import kr.mymedi.dispensing.application.port.inbound.GetDispensingUseCase
import kr.mymedi.dispensing.application.port.inbound.UpdateDispensingUseCase
import kr.mymedi.dispensing.application.port.outbound.DispensingEventPublisher
import kr.mymedi.dispensing.application.port.outbound.DispensingProjection
import kr.mymedi.dispensing.application.port.outbound.DispensingRepository
import kr.mymedi.dispensing.domain.Dispensing
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class DispensingService(
    private val dispensingRepository: DispensingRepository,
    private val dispensingProjection: DispensingProjection,
    private val dispensingEventPublisher: DispensingEventPublisher,
) : CreateDispensingUseCase,
    GetDispensingUseCase,
    UpdateDispensingUseCase {

    override fun getDispensing(id: Long): Dispensing {
        return dispensingRepository.findById(id)
            ?: throw BusinessException(ErrorCode.DISPENSING_NOT_FOUND)
    }

    override fun getDispensingByConsultationId(consultationId: Long): Dispensing? {
        return dispensingProjection.findByConsultationId(consultationId)
    }

    @Transactional
    override fun createDispensing(command: DispensingCreateCommand): Dispensing {
        val dispensing = Dispensing(
            consultationId = command.consultationId,
            userId = command.userId,
            pharmacyId = command.pharmacyId,
            prescription = command.prescription,
            dispensingFee = command.dispensingFee,
            correlationId = command.correlationId,
        )

        val saved = dispensingRepository.save(dispensing)

        dispensingEventPublisher.publishPriceConfirmed(
            dispensingId = saved.id!!,
            userId = saved.userId,
            dispensingFee = saved.dispensingFee,
            correlationId = saved.correlationId,
        )

        return saved
    }

    @Transactional
    override fun startPreparing(id: Long): Dispensing {
        val dispensing = dispensingRepository.findById(id)
            ?: throw BusinessException(ErrorCode.DISPENSING_NOT_FOUND)
        val preparing = dispensing.startPreparing()
        return dispensingRepository.save(preparing)
    }

    @Transactional
    override fun completeDispensing(id: Long): Dispensing {
        val dispensing = dispensingRepository.findById(id)
            ?: throw BusinessException(ErrorCode.DISPENSING_NOT_FOUND)
        val completed = dispensing.complete()
        val saved = dispensingRepository.save(completed)

        dispensingEventPublisher.publishCompleted(
            dispensingId = saved.id!!,
            userId = saved.userId,
            pharmacyId = saved.pharmacyId,
            correlationId = saved.correlationId,
        )

        return saved
    }

    @Transactional
    override fun cancelDispensing(id: Long): Dispensing {
        val dispensing = dispensingRepository.findById(id)
            ?: throw BusinessException(ErrorCode.DISPENSING_NOT_FOUND)
        val cancelled = dispensing.cancel()
        return dispensingRepository.save(cancelled)
    }
}
