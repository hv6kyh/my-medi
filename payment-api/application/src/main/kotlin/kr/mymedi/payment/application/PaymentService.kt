package kr.mymedi.payment.application

import kr.mymedi.common.exception.BusinessException
import kr.mymedi.common.exception.ErrorCode
import kr.mymedi.payment.application.dto.PaymentDto
import kr.mymedi.payment.application.port.inbound.GetPaymentUseCase
import kr.mymedi.payment.application.port.inbound.ProcessPaymentUseCase
import kr.mymedi.payment.application.port.inbound.UpdatePaymentUseCase
import kr.mymedi.payment.application.port.outbound.PaymentEventPublisher
import kr.mymedi.payment.application.port.outbound.PaymentRepository
import kr.mymedi.payment.domain.Payment
import kr.mymedi.payment.domain.PaymentReferenceType
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal

@Service
@Transactional(readOnly = true)
class PaymentService(
    private val paymentRepository: PaymentRepository,
    private val paymentEventPublisher: PaymentEventPublisher,
) : ProcessPaymentUseCase,
    GetPaymentUseCase,
    UpdatePaymentUseCase {

    override fun getPayment(id: Long): PaymentDto {
        val payment =
            paymentRepository.findById(id)
                ?: throw BusinessException(ErrorCode.PAYMENT_NOT_FOUND)
        return PaymentDto.from(payment)
    }

    @Transactional
    override fun processPayment(
        userId: Long,
        amount: BigDecimal,
        referenceType: PaymentReferenceType,
        referenceId: Long,
        correlationId: String,
    ): PaymentDto {
        val payment = Payment(
            userId = userId,
            amount = amount,
            referenceType = referenceType,
            referenceId = referenceId,
            correlationId = correlationId,
        )

        val savedPending = paymentRepository.save(payment)
        val completed = savedPending.complete()
        val saved = paymentRepository.save(completed)

        paymentEventPublisher.publishPaid(
            paymentId = saved.id!!,
            userId = saved.userId,
            amount = saved.amount,
            referenceType = saved.referenceType,
            referenceId = saved.referenceId,
            correlationId = saved.correlationId,
        )

        return PaymentDto.from(saved)
    }

    @Transactional
    override fun completePayment(id: Long): PaymentDto {
        val payment =
            paymentRepository.findById(id)
                ?: throw BusinessException(ErrorCode.PAYMENT_NOT_FOUND)
        val completed = payment.complete()
        val saved = paymentRepository.save(completed)

        paymentEventPublisher.publishPaid(
            paymentId = saved.id!!,
            userId = saved.userId,
            amount = saved.amount,
            referenceType = saved.referenceType,
            referenceId = saved.referenceId,
            correlationId = saved.correlationId,
        )

        return PaymentDto.from(saved)
    }

    @Transactional
    override fun cancelPayment(id: Long): PaymentDto {
        val payment =
            paymentRepository.findById(id)
                ?: throw BusinessException(ErrorCode.PAYMENT_NOT_FOUND)
        val cancelled = payment.cancel()
        val saved = paymentRepository.save(cancelled)
        return PaymentDto.from(saved)
    }

    @Transactional
    override fun refundPayment(id: Long): PaymentDto {
        val payment =
            paymentRepository.findById(id)
                ?: throw BusinessException(ErrorCode.PAYMENT_NOT_FOUND)
        val refunded = payment.refund()
        val saved = paymentRepository.save(refunded)
        return PaymentDto.from(saved)
    }
}
