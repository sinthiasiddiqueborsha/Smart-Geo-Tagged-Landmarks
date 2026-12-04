package com.example.smartlandmarks.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.smartlandmarks.data.local.entity.LandmarkEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LandmarkDao	{
    @Query("SELECT * FROM landmarks WHERE isActive != 0")
    fun getAllLandmarks(): Flow<List<LandmarkEntity>>

    @Query("SELECT * FROM landmarks WHERE isActive != 0")
    suspend fun getAllLandmarksSync(): List<LandmarkEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLandmarks(landmarks: List<LandmarkEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLandmark(landmark: LandmarkEntity)

    @Query("DELETE FROM landmarks")
    suspend fun deleteAllLandmarks()
}
