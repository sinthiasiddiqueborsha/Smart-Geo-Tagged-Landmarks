package com.example.smartlandmarks.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.smartlandmarks.data.model.Landmark

@Entity(tableName = "landmarks")
data class LandmarkEntity(
    @PrimaryKey val id: Int,
    val title: String?,
    val lat: Double?,
    val lon: Double?,
    val image: String?,
    val isActive: Int,
    val visitCount: Int,
    val avgDistance: Double?,
    val score: Double
) {
    fun toLandmark(): Landmark {
        return Landmark(id, title ?: "Untitled", lat ?: 0.0, lon ?: 0.0, image, isActive, visitCount, avgDistance, score)
    }

    companion object {
        fun fromLandmark(landmark: Landmark): LandmarkEntity {
            return LandmarkEntity(
                landmark.id, landmark.title ?: "Untitled", landmark.lat ?: 0.0, landmark.lon ?: 0.0,
                landmark.image, landmark.isActive, landmark.visitCount,
                landmark.avgDistance, landmark.score
            )
        }
    }
}
