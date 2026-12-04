package com.example.smartlandmarks.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.smartlandmarks.data.local.entity.VisitRecordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VisitRecordDao {
    @Query("SELECT * FROM visit_history ORDER BY visitTimestamp DESC")
    fun getAllVisits(): Flow<List<VisitRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVisit(visit: VisitRecordEntity): Long

    @Query("UPDATE visit_history SET status = :status, distance = :distance WHERE id = :id")
    suspend fun updateVisitStatus(id: Long, status: String, distance: Double?)
}
