package kr.mymedi.delivery.infrastructure.messaging

import kr.mymedi.delivery.application.port.outbound.DeliveryEventPublisher
import kr.mymedi.delivery.infrastructure.messaging.event.DeliveryCompletedEvent
import kr.mymedi.delivery.infrastructure.messaging.event.DeliveryStartedEvent
import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component

@Component
class DeliveryEventPublisherAdapter(
    private val kafkaTemplate: KafkaTemplate<String, Any>,
) : DeliveryEventPublisher {
    private val logger = LoggerFactory.getLogger(javaClass)

    companion object {
        const val DELIVERY_EVENTS_TOPIC = "delivery-events"
    }

    override fun publishStarted(
        deliveryId: Long,
        userId: Long,
        address: String,
        trackingNumber: String,
        correlationId: String,
    ) {
        val event = DeliveryStartedEvent(
            correlationId = correlationId,
            deliveryId = deliveryId,
            userId = userId,
            address = address,
            trackingNumber = trackingNumber,
        )

        logger.info(
            "Publishing DeliveryStarted event: correlationId={}, deliveryId={}, trackingNumber={}",
            correlationId, deliveryId, trackingNumber
        )
        kafkaTemplate.send(DELIVERY_EVENTS_TOPIC, correlationId, event)
    }

    override fun publishCompleted(
        deliveryId: Long,
        userId: Long,
        correlationId: String,
    ) {
        val event = DeliveryCompletedEvent(
            correlationId = correlationId,
            deliveryId = deliveryId,
            userId = userId,
        )

        logger.info(
            "Publishing DeliveryCompleted event: correlationId={}, deliveryId={}",
            correlationId, deliveryId
        )
        kafkaTemplate.send(DELIVERY_EVENTS_TOPIC, correlationId, event)
    }
}
