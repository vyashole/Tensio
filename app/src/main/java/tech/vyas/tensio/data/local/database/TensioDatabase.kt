package tech.vyas.tensio.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import tech.vyas.tensio.data.local.converter.DateTimeConverters
import tech.vyas.tensio.data.local.dao.BpEntryDao
import tech.vyas.tensio.data.local.entity.BpEntryEntity

@Database(entities = [BpEntryEntity::class], version = 2)
@TypeConverters(DateTimeConverters::class)
abstract class TensioDatabase : RoomDatabase() {
    abstract fun bpEntryDao(): BpEntryDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE bp_entries ADD COLUMN comments TEXT")
            }
        }
    }
}
