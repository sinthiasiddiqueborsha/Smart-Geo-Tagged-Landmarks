package com.example.smartlandmarks.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.smartlandmarks.data.api.RetrofitClient
import com.example.smartlandmarks.data.local.AppDatabase
import com.example.smartlandmarks.data.model.Landmark
import com.example.smartlandmarks.data.model.VisitRecord
import com.example.smartlandmarks.data.model.VisitResponse
import com.example.smartlandmarks.data.repository.LandmarkRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody

class LandmarkViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: LandmarkRepository

    val landmarks: LiveData<List<Landmark>>
    val visits: LiveData<List<VisitRecord>>

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> get() = _errorMessage

    init {
        val db = AppDatabase.getDatabase(application)
        repository = LandmarkRepository(RetrofitClient.apiService, db)
        landmarks = repository.localLandmarks.asLiveData()
        visits = repository.localVisits.asLiveData()
        refreshLandmarks()
    }

    fun refreshLandmarks() {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.refreshLandmarks()
            result.onFailure { err ->
                _errorMessage.postValue("Failed to load landmarks: ${err.localizedMessage}")
            }
        }
    }

    fun visitLandmark(landmarkId: Int, landmarkName: String, lat: Double, lon: Double, isOnline: Boolean, onResult: (Result<VisitResponse>) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.visitLandmark(landmarkId, landmarkName, lat, lon, isOnline)
            onResult(result)
        }
    }

    fun createLandmark(title: RequestBody, lat: RequestBody, lon: RequestBody, image: MultipartBody.Part?, onResult: (Result<Boolean>) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.createLandmark(title, lat, lon, image)
            onResult(result)
        }
    }

    fun deleteLandmark(landmarkId: Int, onResult: (Result<Boolean>) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.deleteLandmark(landmarkId)
            onResult(result)
        }
    }

    fun restoreLandmark(landmarkId: Int, onResult: (Result<Boolean>) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.restoreLandmark(landmarkId)
            onResult(result)
        }
    }
}
