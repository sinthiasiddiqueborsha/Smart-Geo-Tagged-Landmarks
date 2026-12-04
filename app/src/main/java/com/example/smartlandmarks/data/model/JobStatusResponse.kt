package com.example.smartlandmarks.data.model

import com.google.gson.annotations.SerializedName

data class JobStatusResponse(
    @SerializedName("status") val status: String, // pending, done, failed
    @SerializedName("distance") val distance: Double?,
    @SerializedName("message") val message: String?
)
