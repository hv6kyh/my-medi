package kr.mymedi.dispensing.messaging

import kr.mymedi.dispensing.application.port.inbound.CreateDispensingUseCase
import kr.mymedi.dispensing.application.port.inbound.DispensingCreateCommand
import kr.mymedi.dispensing.application.port.inbound.UpdateDispensingUseCase
import kr.mymedi.dispensing.infrastructure.messaging.dto.PaymentPaidMessage
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component
import java.math.BigDecimal

@Component
class PaymentPaidListener(
    private val createDispensingUseCase: CreateDispensingUseCase,
    private val updateDispensingUseCase: UpdateDispensingUseCase,
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @KafkaListener(
        topics = ["payment-events"],
        groupId = "\${spring.application.name}-group",
    )
    fun handlePaymentPaid(message: PaymentPaidMessage) {
        logger.info(
            "Received PaymentPaid event: correlationId={}, referenceType={}, referenceId={}",
            message.correlationId, message.referenceType, message.referenceId
        )

        when (message.referenceType) {
            "CONSULTATION_FEE" -> handleConsultationPaid(message)
            "DISPENSING_FEE" -> handleDispensingPaid(message)
            else -> logger.warn("Unknown referenceType: {}", message.referenceType)
        }
    }

    private fun handleConsultationPaid(message: PaymentPaidMessage) {
        logger.info(
            "Processing consultation payment: correlationId={}, consultationId={}",
            message.correlationId, message.referenceId
        )

        createDispensingUseCase.createDispensing(
            DispensingCreateCommand(
                consultationId = message.referenceId,
                userId = message.userId,
                pharmacyId = 1L, // TODO: 실제로는 약국 매칭 로직 필요
                prescription = "", // TODO: 처방전 정보는 별도 조회 필요
                dispensingFee = BigDecimal("15000"), // TODO: 실제로는 조제비 계산 로직 필요
                correlationId = message.correlationId,
            )
        )

        logger.info(
            "Dispensing created for consultation: correlationId={}, consultationId={}",
            message.correlationId, message.referenceId
        )
    }

    private fun handleDispensingPaid(message: PaymentPaidMessage) {
        logger.info(
            "Processing dispensing payment: correlationId={}, dispensingId={}",
            message.correlationId, message.referenceId
        )

        updateDispensingUseCase.startPreparing(message.referenceId)

        logger.info(
            "Dispensing started preparing: correlationId={}, dispensingId={}",
            message.correlationId, message.referenceId
        )
    }
}
