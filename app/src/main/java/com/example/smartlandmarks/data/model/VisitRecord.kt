package com.example.smartlandmarks.data.model

data class VisitRecord(
    val id: Long = 0,
    val landmarkId: Int,
    val landmarkName: String,
    val visitTimestamp: Long,
    val distance: Double?,
    val status: String // Pending, Completed, Failed
)
