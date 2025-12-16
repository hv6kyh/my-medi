package kr.mymedi.delivery.messaging

import kr.mymedi.delivery.application.port.inbound.CreateDeliveryUseCase
import kr.mymedi.delivery.application.port.inbound.DeliveryCreateCommand
import kr.mymedi.delivery.infrastructure.messaging.dto.DispensingCompletedMessage
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class DispensingCompletedListener(
    private val createDeliveryUseCase: CreateDeliveryUseCase,
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @KafkaListener(
        topics = ["dispensing-events"],
        groupId = "\${spring.application.name}-group",
    )
    fun handleDispensingCompleted(message: DispensingCompletedMessage) {
        logger.info(
            "Received DispensingCompleted event: correlationId={}, dispensingId={}",
            message.correlationId, message.dispensingId
        )

        createDeliveryUseCase.createDelivery(
            DeliveryCreateCommand(
                dispensingId = message.dispensingId,
                userId = message.userId,
                address = "", // TODO: 실제로는 사용자 주소 조회 필요
                correlationId = message.correlationId,
            )
        )

        logger.info(
            "Delivery created for dispensing: correlationId={}, dispensingId={}",
            message.correlationId, message.dispensingId
        )
    }
}
