package tech.vyas.tensio.data.local.converter

import androidx.room.TypeConverter
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset

class DateTimeConverters {
    @TypeConverter
    fun fromEpochMilli(value: Long): LocalDateTime =
        LocalDateTime.ofInstant(Instant.ofEpochMilli(value), ZoneOffset.UTC)

    @TypeConverter
    fun toEpochMilli(dateTime: LocalDateTime): Long =
        dateTime.toInstant(ZoneOffset.UTC).toEpochMilli()
}
