package kr.mymedi.dispensing.domain

import java.math.BigDecimal
import java.time.LocalDateTime

data class Dispensing(
    val id: Long? = null,
    val consultationId: Long,
    val userId: Long,
    val pharmacyId: Long,
    val prescription: String,
    val dispensingFee: BigDecimal = BigDecimal.ZERO,
    val correlationId: String,
    val status: DispensingStatus = DispensingStatus.PENDING,
    val dispensedAt: LocalDateTime? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun startPreparing(): Dispensing {
        require(status == DispensingStatus.PENDING) {
            "Cannot start preparing dispensing that is not pending"
        }
        return copy(
            status = DispensingStatus.PREPARING,
            updatedAt = LocalDateTime.now(),
        )
    }

    fun complete(): Dispensing {
        require(status == DispensingStatus.PREPARING) {
            "Cannot complete dispensing that is not preparing"
        }
        return copy(
            status = DispensingStatus.COMPLETED,
            dispensedAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now(),
        )
    }

    fun cancel(): Dispensing {
        require(status in listOf(DispensingStatus.PENDING, DispensingStatus.PREPARING)) {
            "Cannot cancel dispensing that is already completed or cancelled"
        }
        return copy(
            status = DispensingStatus.CANCELLED,
            updatedAt = LocalDateTime.now(),
        )
    }
}

enum class DispensingStatus {
    PENDING,
    PREPARING,
    COMPLETED,
    CANCELLED,
}
