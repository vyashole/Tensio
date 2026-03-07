package tech.vyas.tensio.data.local.converter

import androidx.room.TypeConverter
import java.time.LocalDateTime
import java.time.ZoneOffset

class DateTimeConverters {
    @TypeConverter
    fun fromEpochMilli(value: Long): LocalDateTime =
        LocalDateTime.ofEpochSecond(
            value / 1000,
            ((value % 1000) * 1_000_000).toInt(),
            ZoneOffset.UTC
        )

    @TypeConverter
    fun toEpochMilli(dateTime: LocalDateTime): Long =
        dateTime.toInstant(ZoneOffset.UTC).toEpochMilli()
}
