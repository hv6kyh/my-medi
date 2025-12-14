package kr.mymedi.dispensing.application.port.outbound

import kr.mymedi.dispensing.domain.Dispensing
import kr.mymedi.dispensing.domain.DispensingStatus

interface DispensingProjection {
    fun findByConsultationId(consultationId: Long): Dispensing?

    fun findByPharmacyId(pharmacyId: Long): List<Dispensing>

    fun findByStatus(status: DispensingStatus): List<Dispensing>
}
