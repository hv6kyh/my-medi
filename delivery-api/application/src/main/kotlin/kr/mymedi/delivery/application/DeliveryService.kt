package kr.mymedi.delivery.application

import kr.mymedi.common.exception.BusinessException
import kr.mymedi.common.exception.ErrorCode
import kr.mymedi.delivery.application.port.inbound.CreateDeliveryUseCase
import kr.mymedi.delivery.application.port.inbound.DeliveryCreateCommand
import kr.mymedi.delivery.application.port.inbound.GetDeliveryUseCase
import kr.mymedi.delivery.application.port.inbound.UpdateDeliveryUseCase
import kr.mymedi.delivery.application.port.outbound.DeliveryEventPublisher
import kr.mymedi.delivery.application.port.outbound.DeliveryProjection
import kr.mymedi.delivery.application.port.outbound.DeliveryRepository
import kr.mymedi.delivery.domain.Delivery
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class DeliveryService(
    private val deliveryRepository: DeliveryRepository,
    private val deliveryProjection: DeliveryProjection,
    private val deliveryEventPublisher: DeliveryEventPublisher,
) : CreateDeliveryUseCase,
    GetDeliveryUseCase,
    UpdateDeliveryUseCase {

    override fun getDelivery(id: Long): Delivery {
        return deliveryRepository.findById(id)
            ?: throw BusinessException(ErrorCode.DELIVERY_NOT_FOUND)
    }

    override fun getDeliveryByDispensingId(dispensingId: Long): Delivery? {
        return deliveryProjection.findByDispensingId(dispensingId)
    }

    override fun getDeliveryByTrackingNumber(trackingNumber: String): Delivery? {
        return deliveryProjection.findByTrackingNumber(trackingNumber)
    }

    @Transactional
    override fun createDelivery(command: DeliveryCreateCommand): Delivery {
        val delivery = Delivery(
            dispensingId = command.dispensingId,
            userId = command.userId,
            address = command.address,
            correlationId = command.correlationId,
        )

        val saved = deliveryRepository.save(delivery)
        return saved
    }

    @Transactional
    override fun startDelivery(id: Long, trackingNumber: String): Delivery {
        val delivery = deliveryRepository.findById(id)
            ?: throw BusinessException(ErrorCode.DELIVERY_NOT_FOUND)
        val started = delivery.startDelivery(trackingNumber)
        val saved = deliveryRepository.save(started)

        deliveryEventPublisher.publishStarted(
            deliveryId = saved.id!!,
            userId = saved.userId,
            address = saved.address,
            trackingNumber = saved.trackingNumber!!,
            correlationId = saved.correlationId,
        )

        return saved
    }

    @Transactional
    override fun completeDelivery(id: Long): Delivery {
        val delivery = deliveryRepository.findById(id)
            ?: throw BusinessException(ErrorCode.DELIVERY_NOT_FOUND)
        val completed = delivery.complete()
        val saved = deliveryRepository.save(completed)

        deliveryEventPublisher.publishCompleted(
            deliveryId = saved.id!!,
            userId = saved.userId,
            correlationId = saved.correlationId,
        )

        return saved
    }

    @Transactional
    override fun cancelDelivery(id: Long): Delivery {
        val delivery = deliveryRepository.findById(id)
            ?: throw BusinessException(ErrorCode.DELIVERY_NOT_FOUND)
        val cancelled = delivery.cancel()
        return deliveryRepository.save(cancelled)
    }
}
