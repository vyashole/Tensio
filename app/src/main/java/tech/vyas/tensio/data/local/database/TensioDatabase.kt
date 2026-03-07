package tech.vyas.tensio.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import tech.vyas.tensio.data.local.converter.DateTimeConverters
import tech.vyas.tensio.data.local.dao.BpEntryDao
import tech.vyas.tensio.data.local.entity.BpEntryEntity

@Database(entities = [BpEntryEntity::class], version = 1)
@TypeConverters(DateTimeConverters::class)
abstract class TensioDatabase : RoomDatabase() {
    abstract fun bpEntryDao(): BpEntryDao
}
