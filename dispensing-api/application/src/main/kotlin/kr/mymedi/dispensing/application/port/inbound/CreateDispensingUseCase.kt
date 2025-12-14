package kr.mymedi.dispensing.application.port.inbound

import kr.mymedi.dispensing.domain.Dispensing

data class DispensingCreateCommand(
    val consultationId: Long,
    val pharmacyId: Long,
    val prescription: String,
)

interface CreateDispensingUseCase {
    fun createDispensing(command: DispensingCreateCommand): Dispensing
}
