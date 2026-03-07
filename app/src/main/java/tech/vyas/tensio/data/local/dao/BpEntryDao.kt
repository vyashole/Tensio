package tech.vyas.tensio.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import tech.vyas.tensio.data.local.entity.BpEntryEntity

@Dao
interface BpEntryDao {
    @Query("SELECT * FROM bp_entries ORDER BY measuredAt DESC")
    fun getAllEntries(): Flow<List<BpEntryEntity>>

    @Insert
    suspend fun insert(entity: BpEntryEntity)

    @Update
    suspend fun update(entity: BpEntryEntity)

    @Delete
    suspend fun delete(entity: BpEntryEntity)
}
