package tech.vyas.tensio.domain.repository

import kotlinx.coroutines.flow.Flow
import tech.vyas.tensio.domain.model.BpEntry

interface BpEntryRepository {
    fun getAllEntries(): Flow<List<BpEntry>>
    suspend fun addEntry(entry: BpEntry)
    suspend fun updateEntry(entry: BpEntry)
    suspend fun deleteEntry(entry: BpEntry)
}
