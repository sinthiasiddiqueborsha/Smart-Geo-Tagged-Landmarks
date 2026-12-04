package com.example.smartlandmarks.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.smartlandmarks.data.local.entity.PendingQueueEntity

@Dao
interface PendingQueueDao {
    @Query("SELECT * FROM pending_queue")
    suspend fun getAllPending(): List<PendingQueueEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPending(pending: PendingQueueEntity)

    @Delete
    suspend fun deletePending(pending: PendingQueueEntity)
}
