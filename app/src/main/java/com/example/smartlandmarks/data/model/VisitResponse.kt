package com.example.smartlandmarks.data.model

import com.google.gson.annotations.SerializedName

data class VisitResponse(
    @SerializedName("status") val status: String,
    @SerializedName("job_id") val jobId: Int?,
    @SerializedName("message") val message: String?
)
