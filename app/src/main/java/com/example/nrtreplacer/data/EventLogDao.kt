package com.example.nrtreplacer.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EventLogDao {
    @Insert
    suspend fun insert(event: EventLog)

    @androidx.room.Update
    suspend fun update(event: EventLog)

    @androidx.room.Update
    suspend fun updateAll(events: List<EventLog>)

    @Query("SELECT * FROM event_log ORDER BY timestamp DESC")
    fun getAllEvents(): Flow<List<EventLog>>

    @Query("SELECT * FROM event_log ORDER BY timestamp DESC")
    suspend fun getAllEventsSnapshot(): List<EventLog>

    @Query("SELECT * FROM event_log WHERE timestamp >= :minTimestamp ORDER BY timestamp DESC")
    suspend fun getRecentEventsSnapshot(minTimestamp: Long): List<EventLog>

    @Query("DELETE FROM event_log")
    suspend fun clearAll()
}

