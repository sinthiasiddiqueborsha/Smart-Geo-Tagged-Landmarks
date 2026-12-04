package com.example.smartlandmarks.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pending_queue")
data class PendingQueueEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val landmarkId: Int,
    val userLat: Double,
    val userLon: Double,
    val timestamp: Long
)
