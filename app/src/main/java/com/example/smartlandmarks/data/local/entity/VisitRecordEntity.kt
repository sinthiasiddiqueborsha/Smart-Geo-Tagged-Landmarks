package com.example.smartlandmarks.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.smartlandmarks.data.model.VisitRecord

@Entity(tableName = "visit_history")
data class VisitRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val landmarkId: Int,
    val landmarkName: String,
    val visitTimestamp: Long,
    val distance: Double?,
    val status: String // Pending, Completed, Failed
) {
    fun toVisitRecord(): VisitRecord {
        return VisitRecord(id, landmarkId, landmarkName, visitTimestamp, distance, status)
    }

    companion object {
        fun fromVisitRecord(record: VisitRecord): VisitRecordEntity {
            return VisitRecordEntity(record.id, record.landmarkId, record.landmarkName, record.visitTimestamp, record.distance, record.status)
        }
    }
}
