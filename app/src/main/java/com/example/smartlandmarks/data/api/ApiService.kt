package com.example.smartlandmarks.data.api

import com.example.smartlandmarks.data.model.JobStatusResponse
import com.example.smartlandmarks.data.model.Landmark
import com.example.smartlandmarks.data.model.VisitRequest
import com.example.smartlandmarks.data.model.VisitResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query

interface ApiService {

    @GET("api.php")
    suspend fun getLandmarks(
        @Query("action") action: String,
        @Query("key") key: String
    ): List<Landmark>

    @GET("api.php")
    suspend fun getLandmarksRaw(
        @Query("action") action: String,
        @Query("key") key: String
    ): ResponseBody

    @POST("api.php")
    suspend fun visitLandmark(
        @Query("action") action: String,
        @Query("key") key: String,
        @Body request: VisitRequest
    ): VisitResponse

    @GET("api.php")
    suspend fun getJobStatus(
        @Query("action") action: String,
        @Query("key") key: String,
        @Query("job_id") jobId: Int
    ): JobStatusResponse

    @Multipart
    @POST("api.php")
    suspend fun createLandmark(
        @Query("action") action: String,
        @Query("key") key: String,
        @Part("title") title: RequestBody,
        @Part("lat") lat: RequestBody,
        @Part("lon") lon: RequestBody,
        @Part image: MultipartBody.Part?
    ): Response<ResponseBody>

    @FormUrlEncoded
    @POST("api.php")
    suspend fun deleteLandmark(
        @Query("action") action: String,
        @Query("key") key: String,
        @Field("landmark_id") landmarkId: Int
    ): Response<ResponseBody>

    @FormUrlEncoded
    @POST("api.php")
    suspend fun restoreLandmark(
        @Query("action") action: String,
        @Query("key") key: String,
        @Field("landmark_id") landmarkId: Int
    ): Response<ResponseBody>
}
