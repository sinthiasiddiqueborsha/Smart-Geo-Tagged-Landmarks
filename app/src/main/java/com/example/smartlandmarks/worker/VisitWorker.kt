package com.example.smartlandmarks.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.smartlandmarks.data.api.RetrofitClient
import com.example.smartlandmarks.data.local.AppDatabase
import kotlinx.coroutines.delay

class VisitWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val jobId = inputData.getInt("JOB_ID", -1)
        val visitRecordId = inputData.getLong("VISIT_RECORD_ID", -1L)

        if (jobId == -1 || visitRecordId == -1L) {
            return Result.failure()
        }

        val apiService = RetrofitClient.apiService
        val database = AppDatabase.getDatabase(applicationContext)
        val visitDao = database.visitRecordDao()

        var attempts = 0
        val maxAttempts = 20 // Poll up to 20 times (~80 seconds)

        while (attempts < maxAttempts) {
            try {
                val response = apiService.getJobStatus("get_job_status", "22301041", jobId = jobId)
                when (response.status.lowercase()) {
                    "done" -> {
                        visitDao.updateVisitStatus(visitRecordId, "Completed", response.distance)
                        return Result.success()
                    }
                    "failed" -> {
                        visitDao.updateVisitStatus(visitRecordId, "Failed", null)
                        return Result.failure()
                    }
                    "pending" -> {
                        // Keep polling
                    }
                }
            } catch (e: Exception) {
                // Transient error, retry
            }

            attempts++
            delay(4000)
        }

        visitDao.updateVisitStatus(visitRecordId, "Failed", null)
        return Result.failure()
    }
}
