package com.example.smartlandmarks.data.model

import com.google.gson.annotations.SerializedName

data class Landmark(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String?,
    @SerializedName("lat") val lat: Double?,
    @SerializedName("lon") val lon: Double?,
    @SerializedName("image") val image: String?,
    @SerializedName("is_active") val isActive: Int = 1,
    @SerializedName("visit_count") val visitCount: Int = 0,
    @SerializedName("avg_distance") val avgDistance: Double? = 0.0,
    @SerializedName("score") val score: Double = 0.0
)
