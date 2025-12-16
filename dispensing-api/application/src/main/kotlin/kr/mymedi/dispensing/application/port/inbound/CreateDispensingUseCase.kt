package kr.mymedi.dispensing.application.port.inbound

import kr.mymedi.dispensing.domain.Dispensing
import java.math.BigDecimal

data class DispensingCreateCommand(
    val consultationId: Long,
    val userId: Long,
    val pharmacyId: Long,
    val prescription: String,
    val dispensingFee: BigDecimal,
    val correlationId: String,
)

interface CreateDispensingUseCase {
    fun createDispensing(command: DispensingCreateCommand): Dispensing
}
