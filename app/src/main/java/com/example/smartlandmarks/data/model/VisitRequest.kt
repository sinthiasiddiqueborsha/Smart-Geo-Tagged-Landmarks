package com.example.smartlandmarks.data.model

import com.google.gson.annotations.SerializedName

data class VisitRequest(
    @SerializedName("landmark_id") val landmarkId: Int,
    @SerializedName("user_lat") val userLat: Double,
    @SerializedName("user_lon") val userLon: Double
)
