package com.example.nrtreplacer.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface SpatioTemporalClusterDao {
    @Query("SELECT * FROM spatio_temporal_clusters")
    suspend fun getAllClusters(): List<SpatioTemporalCluster>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(clusters: List<SpatioTemporalCluster>)

    @Query("SELECT * FROM spatio_temporal_clusters WHERE label IS NULL")
    suspend fun getUnnamedClusters(): List<SpatioTemporalCluster>

    @androidx.room.Update
    suspend fun update(cluster: SpatioTemporalCluster)

    @Query("DELETE FROM spatio_temporal_clusters")
    suspend fun clearAll()
}

