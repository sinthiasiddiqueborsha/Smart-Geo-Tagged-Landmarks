package com.example.smartlandmarks.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.smartlandmarks.data.api.RetrofitClient
import com.example.smartlandmarks.data.local.AppDatabase
import com.example.smartlandmarks.data.model.VisitRequest

class SyncWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val database = AppDatabase.getDatabase(applicationContext)
        val pendingDao = database.pendingQueueDao()
        val apiService = RetrofitClient.apiService

        val pendingList = pendingDao.getAllPending()
        if (pendingList.isEmpty()) return Result.success()

        for (pending in pendingList) {
            try {
                val response = apiService.visitLandmark("visit_landmark", "22301041", request = VisitRequest(pending.landmarkId, pending.userLat, pending.userLon))
                if (response.status == "pending" && response.jobId != null) {
                    pendingDao.deletePending(pending)
                }
            } catch (e: Exception) {
                return Result.retry()
            }
        }

        return Result.success()
    }
}
