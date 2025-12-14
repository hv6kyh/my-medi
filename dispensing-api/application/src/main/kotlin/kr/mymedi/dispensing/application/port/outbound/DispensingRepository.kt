package kr.mymedi.dispensing.application.port.outbound

import kr.mymedi.dispensing.domain.Dispensing

interface DispensingRepository {
    fun save(dispensing: Dispensing): Dispensing

    fun findById(id: Long): Dispensing?

    fun deleteById(id: Long)
}
