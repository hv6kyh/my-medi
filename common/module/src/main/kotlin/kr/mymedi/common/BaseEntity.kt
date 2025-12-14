package kr.mymedi.common

import java.time.LocalDateTime

abstract class BaseEntity(
    open val id: Long? = null,
    open val createdAt: LocalDateTime = LocalDateTime.now(),
    open val updatedAt: LocalDateTime = LocalDateTime.now(),
)
