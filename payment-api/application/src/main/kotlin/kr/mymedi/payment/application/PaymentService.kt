package kr.mymedi.payment.application

import kr.mymedi.common.exception.BusinessException
import kr.mymedi.common.exception.ErrorCode
import kr.mymedi.payment.application.dto.PaymentCreateDto
import kr.mymedi.payment.application.dto.PaymentDto
import kr.mymedi.payment.application.port.inbound.CreatePaymentUseCase
import kr.mymedi.payment.application.port.inbound.GetPaymentUseCase
import kr.mymedi.payment.application.port.inbound.UpdatePaymentUseCase
import kr.mymedi.payment.application.port.outbound.PaymentProjection
import kr.mymedi.payment.application.port.outbound.PaymentRepository
import kr.mymedi.payment.domain.Payment
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class PaymentService(
    private val paymentRepository: PaymentRepository,
    private val paymentProjection: PaymentProjection,
) : CreatePaymentUseCase,
    GetPaymentUseCase,
    UpdatePaymentUseCase {
    override fun getPayment(id: Long): PaymentDto {
        val payment =
            paymentRepository.findById(id)
                ?: throw BusinessException(ErrorCode.PAYMENT_NOT_FOUND)
        return PaymentDto.from(payment)
    }

    override fun getPaymentByConsultationId(consultationId: Long): PaymentDto? {
        val payment = paymentProjection.findByConsultationId(consultationId)
        return payment?.let { PaymentDto.from(it) }
    }

    @Transactional
    override fun createPayment(dto: PaymentCreateDto): PaymentDto {
        val payment =
            Payment(
                consultationId = dto.consultationId,
                userId = dto.userId,
                amount = dto.amount,
                paymentMethod = dto.paymentMethod,
            )
        val saved = paymentRepository.save(payment)
        return PaymentDto.from(saved)
    }

    @Transactional
    override fun completePayment(id: Long): PaymentDto {
        val payment =
            paymentRepository.findById(id)
                ?: throw BusinessException(ErrorCode.PAYMENT_NOT_FOUND)
        val completed = payment.complete()
        val saved = paymentRepository.save(completed)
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
