package kr.mymedi.dispensing.application.port.outbound

import java.math.BigDecimal

interface DispensingEventPublisher {
    fun publishPriceConfirmed(
        dispensingId: Long,
        userId: Long,
        dispensingFee: BigDecimal,
        correlationId: String,
    )

    fun publishCompleted(
        dispensingId: Long,
        userId: Long,
        pharmacyId: Long,
        correlationId: String,
    )
}
