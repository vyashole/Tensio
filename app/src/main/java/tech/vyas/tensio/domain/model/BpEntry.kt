package tech.vyas.tensio.domain.model

import java.time.LocalDateTime

data class BpEntry(
    val entryId: Long = 0,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val measuredAt: LocalDateTime,
    val systolic: Int,
    val diastolic: Int,
    val pulse: Int,
    val comments: String? = null
)
