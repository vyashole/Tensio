package tech.vyas.tensio.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bp_entries")
data class BpEntryEntity(
    @PrimaryKey(autoGenerate = true) val entryId: Long = 0,
    val createdAt: Long,
    val measuredAt: Long,
    val systolic: Int,
    val diastolic: Int,
    val pulse: Int,
    val comments: String? = null
)
