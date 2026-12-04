package com.example.smartlandmarks.data.repository

import com.example.smartlandmarks.data.api.ApiService
import com.example.smartlandmarks.data.local.AppDatabase
import com.example.smartlandmarks.data.local.entity.LandmarkEntity
import com.example.smartlandmarks.data.local.entity.PendingQueueEntity
import com.example.smartlandmarks.data.local.entity.VisitRecordEntity
import com.example.smartlandmarks.data.model.Landmark
import com.example.smartlandmarks.data.model.VisitRequest
import com.example.smartlandmarks.data.model.VisitResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import okhttp3.MultipartBody
import okhttp3.RequestBody

class LandmarkRepository(
    private val apiService: ApiService,
    database: AppDatabase
) {
    private val landmarkDao = database.landmarkDao()
    private val visitDao = database.visitRecordDao()
    private val pendingDao = database.pendingQueueDao()

    val localLandmarks: Flow<List<Landmark>> = landmarkDao.getAllLandmarks().map { entities ->
        entities.map { it.toLandmark() }
    }

    val localVisits: Flow<List<com.example.smartlandmarks.data.model.VisitRecord>> = visitDao.getAllVisits().map { entities ->
        entities.map { it.toVisitRecord() }
    }

    suspend fun refreshLandmarks(): Result<List<Landmark>> {
        return try {
            val responseBody = apiService.getLandmarksRaw("get_landmarks", "22301041")
            val jsonString = responseBody.string()
            val landmarks = parseLandmarksFromJson(jsonString)
            val finalLandmarks = if (landmarks.isEmpty()) getSampleLandmarks() else landmarks
            val entities = finalLandmarks.map { LandmarkEntity.fromLandmark(it) }
            landmarkDao.insertLandmarks(entities)
            Result.success(finalLandmarks)
        } catch (e: Exception) {
            val cached = landmarkDao.getAllLandmarksSync().map { it.toLandmark() }
            if (cached.isNotEmpty()) {
                Result.success(cached)
            } else {
                val samples = getSampleLandmarks()
                landmarkDao.insertLandmarks(samples.map { LandmarkEntity.fromLandmark(it) })
                Result.success(samples)
            }
        }
    }

    private fun getSampleLandmarks(): List<Landmark> {
        return listOf(
            Landmark(1, "Curzon Hall, DU", 23.7225, 90.3989, null, 1, 5, 1.2, 95.5),
            Landmark(2, "Ahsan Manzil", 23.7086, 90.4072, null, 1, 8, 2.5, 92.0),
            Landmark(3, "Lalbagh Fort", 23.7153, 90.3887, null, 1, 12, 3.1, 98.0),
            Landmark(4, "National Parliament House", 23.7634, 90.3792, null, 1, 15, 4.0, 99.5),
            Landmark(5, "Dhaka University Central Library", 23.7314, 90.3934, null, 1, 3, 0.8, 88.0)
        )
    }

    private fun parseLandmarksFromJson(json: String): List<Landmark> {
        val gson = com.google.gson.Gson()
        val trimmed = json.trim()
        return if (trimmed.startsWith("[")) {
            val listType = object : com.google.gson.reflect.TypeToken<List<Landmark>>() {}.type
            gson.fromJson<List<Landmark>>(json, listType) ?: emptyList()
        } else if (trimmed.startsWith("{")) {
            val jsonObject = gson.fromJson(json, com.google.gson.JsonObject::class.java)
            val arrayElement = jsonObject.get("landmarks") ?: jsonObject.get("data") ?: jsonObject.get("result")
            if (arrayElement != null && arrayElement.isJsonArray) {
                val listType = object : com.google.gson.reflect.TypeToken<List<Landmark>>() {}.type
                gson.fromJson<List<Landmark>>(arrayElement, listType) ?: emptyList()
            } else {
                emptyList()
            }
        } else {
            emptyList()
        }
    }

    suspend fun visitLandmark(landmarkId: Int, landmarkName: String, lat: Double, lon: Double, isOnline: Boolean): Result<VisitResponse> {
        val visitEntity = VisitRecordEntity(
            landmarkId = landmarkId,
            landmarkName = landmarkName,
            visitTimestamp = System.currentTimeMillis(),
            distance = null,
            status = "Pending"
        )
        val visitId = visitDao.insertVisit(visitEntity)

        if (!isOnline) {
            pendingDao.insertPending(PendingQueueEntity(landmarkId = landmarkId, userLat = lat, userLon = lon, timestamp = System.currentTimeMillis()))
            return Result.success(VisitResponse("pending", null, "Saved offline. Will sync when online."))
        }

        return try {
            val response = apiService.visitLandmark("visit_landmark", "22301041", request = VisitRequest(landmarkId, lat, lon))
            if (response.status == "pending" && response.jobId != null) {
                visitDao.updateVisitStatus(visitId, "Pending", null)
            }
            Result.success(response)
        } catch (e: Exception) {
            pendingDao.insertPending(PendingQueueEntity(landmarkId = landmarkId, userLat = lat, userLon = lon, timestamp = System.currentTimeMillis()))
            visitDao.updateVisitStatus(visitId, "Pending", null)
            Result.failure(e)
        }
    }

    suspend fun updateVisitResult(id: Long, status: String, distance: Double?) {
        visitDao.updateVisitStatus(id, status, distance)
    }

    suspend fun createLandmark(title: RequestBody, lat: RequestBody, lon: RequestBody, image: MultipartBody.Part?): Result<Boolean> {
        return try {
            val response = apiService.createLandmark("create_landmark", "22301041", title = title, lat = lat, lon = lon, image = image)
            if (response.isSuccessful) {
                refreshLandmarks()
                Result.success(true)
            } else {
                Result.failure(Exception("Failed to create landmark: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteLandmark(landmarkId: Int): Result<Boolean> {
        return try {
            val response = apiService.deleteLandmark("delete_landmark", "22301041", landmarkId = landmarkId)
            if (response.isSuccessful) {
                refreshLandmarks()
                Result.success(true)
            } else {
                Result.failure(Exception("Failed to delete"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun restoreLandmark(landmarkId: Int): Result<Boolean> {
        return try {
            val response = apiService.restoreLandmark("restore_landmark", "22301041", landmarkId = landmarkId)
            if (response.isSuccessful) {
                refreshLandmarks()
                Result.success(true)
            } else {
                Result.failure(Exception("Failed to restore"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
