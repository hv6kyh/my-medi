package kr.mymedi.consultation.application.port.outbound

import java.math.BigDecimal

interface ConsultationEventPublisher {
    fun publishConsultationCompleted(
        consultationId: Long,
        userId: Long,
        doctorId: Long,
        consultationFee: BigDecimal,
        prescription: String,
        correlationId: String,
    )
}
