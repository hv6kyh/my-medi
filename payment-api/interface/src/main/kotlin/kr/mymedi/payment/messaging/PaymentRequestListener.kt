package kr.mymedi.payment.messaging

import kr.mymedi.payment.application.port.inbound.ProcessPaymentUseCase
import kr.mymedi.payment.domain.PaymentReferenceType
import kr.mymedi.payment.infrastructure.messaging.dto.PaymentRequestMessage
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class PaymentRequestListener(
    private val processPaymentUseCase: ProcessPaymentUseCase,
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @KafkaListener(
        topics = ["consultation-events", "dispensing-events"],
        groupId = "\${spring.application.name}-group",
    )
    fun handlePaymentRequest(message: PaymentRequestMessage) {
        logger.info(
            "Received payment request: correlationId={}, referenceType={}, referenceId={}, amount={}",
            message.correlationId, message.referenceType, message.referenceId, message.amount
        )

        processPaymentUseCase.processPayment(
            userId = message.userId,
            amount = message.amount,
            referenceType = PaymentReferenceType.valueOf(message.referenceType),
            referenceId = message.referenceId,
            correlationId = message.correlationId,
        )

        logger.info(
            "Payment processed: correlationId={}, referenceType={}, referenceId={}",
            message.correlationId, message.referenceType, message.referenceId
        )
    }
}
