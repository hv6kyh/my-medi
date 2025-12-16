package kr.mymedi.dispensing.infrastructure.messaging

import kr.mymedi.dispensing.application.port.outbound.DispensingEventPublisher
import kr.mymedi.dispensing.infrastructure.messaging.event.DispensingCompletedEvent
import kr.mymedi.dispensing.infrastructure.messaging.event.DispensingPriceConfirmedEvent
import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component
import java.math.BigDecimal

@Component
class DispensingEventPublisherAdapter(
    private val kafkaTemplate: KafkaTemplate<String, Any>,
) : DispensingEventPublisher {
    private val logger = LoggerFactory.getLogger(javaClass)

    companion object {
        const val DISPENSING_EVENTS_TOPIC = "dispensing-events"
    }

    override fun publishPriceConfirmed(
        dispensingId: Long,
        userId: Long,
        dispensingFee: BigDecimal,
        correlationId: String,
    ) {
        val event = DispensingPriceConfirmedEvent(
            correlationId = correlationId,
            dispensingId = dispensingId,
            userId = userId,
            dispensingFee = dispensingFee,
            referenceType = "DISPENSING_FEE",
            referenceId = dispensingId,
            amount = dispensingFee,
        )

        logger.info(
            "Publishing DispensingPriceConfirmed event: correlationId={}, dispensingId={}, dispensingFee={}",
            correlationId, dispensingId, dispensingFee
        )
        kafkaTemplate.send(DISPENSING_EVENTS_TOPIC, correlationId, event)
    }

    override fun publishCompleted(
        dispensingId: Long,
        userId: Long,
        pharmacyId: Long,
        correlationId: String,
    ) {
        val event = DispensingCompletedEvent(
            correlationId = correlationId,
            dispensingId = dispensingId,
            userId = userId,
            pharmacyId = pharmacyId,
        )

        logger.info(
            "Publishing DispensingCompleted event: correlationId={}, dispensingId={}",
            correlationId, dispensingId
        )
        kafkaTemplate.send(DISPENSING_EVENTS_TOPIC, correlationId, event)
    }
}
