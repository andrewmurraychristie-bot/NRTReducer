package com.example.nrtreplacer.data
import androidx.room.*
import kotlinx.coroutines.flow.Flow

class Converters {
    @TypeConverter fun fromEventType(v: EventType) = v.name
    @TypeConverter fun toEventType(v: String) = EventType.valueOf(v)
    @TypeConverter fun fromParadoxReason(v: ParadoxReason) = v.name
    @TypeConverter fun toParadoxReason(v: String) = ParadoxReason.valueOf(v)
}



