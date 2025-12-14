package kr.mymedi.dispensing.application.port.inbound

import kr.mymedi.dispensing.domain.Dispensing

interface GetDispensingUseCase {
    fun getDispensing(id: Long): Dispensing

    fun getDispensingByConsultationId(consultationId: Long): Dispensing?
}
