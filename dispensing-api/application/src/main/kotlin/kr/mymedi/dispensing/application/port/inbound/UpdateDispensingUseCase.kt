package kr.mymedi.dispensing.application.port.inbound

import kr.mymedi.dispensing.domain.Dispensing

interface UpdateDispensingUseCase {
    fun startPreparing(id: Long): Dispensing

    fun completeDispensing(id: Long): Dispensing

    fun cancelDispensing(id: Long): Dispensing
}
