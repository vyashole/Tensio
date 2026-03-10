package tech.vyas.tensio.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import tech.vyas.tensio.data.local.dao.BpEntryDao
import tech.vyas.tensio.data.local.entity.BpEntryEntity
import tech.vyas.tensio.domain.model.BpEntry
import tech.vyas.tensio.domain.repository.BpEntryRepository
import java.time.LocalDateTime
import java.time.ZoneOffset
import javax.inject.Inject

class BpEntryRepositoryImpl @Inject constructor(
    private val dao: BpEntryDao
) : BpEntryRepository {

    override fun getAllEntries(): Flow<List<BpEntry>> =
        dao.getAllEntries().map { entities -> entities.map { it.toDomain() } }

    override suspend fun addEntry(entry: BpEntry) =
        dao.insert(entry.toEntity())

    override suspend fun updateEntry(entry: BpEntry) =
        dao.update(entry.toEntity())

    override suspend fun deleteEntry(entry: BpEntry) =
        dao.delete(entry.toEntity())

    private fun BpEntryEntity.toDomain() = BpEntry(
        entryId = entryId,
        createdAt = fromEpochMilli(createdAt),
        measuredAt = fromEpochMilli(measuredAt),
        systolic = systolic,
        diastolic = diastolic,
        pulse = pulse,
        comments = comments
    )

    private fun BpEntry.toEntity() = BpEntryEntity(
        entryId = entryId,
        createdAt = toEpochMilli(createdAt),
        measuredAt = toEpochMilli(measuredAt),
        systolic = systolic,
        diastolic = diastolic,
        pulse = pulse,
        comments = comments
    )

    private fun fromEpochMilli(value: Long): LocalDateTime =
        LocalDateTime.ofEpochSecond(
            value / 1000,
            ((value % 1000) * 1_000_000).toInt(),
            ZoneOffset.UTC
        )

    private fun toEpochMilli(dateTime: LocalDateTime): Long =
        dateTime.toInstant(ZoneOffset.UTC).toEpochMilli()
}
