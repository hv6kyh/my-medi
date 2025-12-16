package kr.mymedi.payment.infrastructure.messaging

import kr.mymedi.payment.application.port.outbound.PaymentEventPublisher
import kr.mymedi.payment.domain.PaymentReferenceType
import kr.mymedi.payment.infrastructure.messaging.event.PaymentPaidEvent
import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component
import java.math.BigDecimal

@Component
class PaymentEventPublisherAdapter(
    private val kafkaTemplate: KafkaTemplate<String, Any>,
) : PaymentEventPublisher {
    private val logger = LoggerFactory.getLogger(javaClass)

    companion object {
        const val PAYMENT_EVENTS_TOPIC = "payment-events"
    }

    override fun publishPaid(
        paymentId: Long,
        userId: Long,
        amount: BigDecimal,
        referenceType: PaymentReferenceType,
        referenceId: Long,
        correlationId: String,
    ) {
        val event = PaymentPaidEvent(
            correlationId = correlationId,
            paymentId = paymentId,
            userId = userId,
            amount = amount,
            referenceType = referenceType.name,
            referenceId = referenceId,
        )

        logger.info(
            "Publishing PaymentPaid event: correlationId={}, paymentId={}, referenceType={}, referenceId={}",
            correlationId, paymentId, referenceType, referenceId
        )
        kafkaTemplate.send(PAYMENT_EVENTS_TOPIC, correlationId, event)
    }
}
