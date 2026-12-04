package com.example.smartlandmarks.ui.landmarks

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.bumptech.glide.Glide
import com.example.smartlandmarks.R
import com.example.smartlandmarks.location.LocationHelper
import com.example.smartlandmarks.ui.LandmarkViewModel
import com.example.smartlandmarks.worker.VisitWorker
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class LandmarkDetailActivity : AppCompatActivity() {

    private val viewModel: LandmarkViewModel by viewModels()
    private lateinit var locationHelper: LocationHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_landmark_detail)

        locationHelper = LocationHelper(this)

        val id = intent.getIntExtra("LANDMARK_ID", -1)
        val title = intent.getStringExtra("LANDMARK_TITLE") ?: ""
        val lat = intent.getDoubleExtra("LANDMARK_LAT", 0.0)
        val lon = intent.getDoubleExtra("LANDMARK_LON", 0.0)
        val image = intent.getStringExtra("LANDMARK_IMAGE")
        val score = intent.getDoubleExtra("LANDMARK_SCORE", 0.0)
        val visits = intent.getIntExtra("LANDMARK_VISITS", 0)
        val dist = intent.getDoubleExtra("LANDMARK_DIST", 0.0)

        val ivImage = findViewById<ImageView>(R.id.iv_detail_image)
        val tvTitle = findViewById<TextView>(R.id.tv_detail_title)
        val tvScore = findViewById<TextView>(R.id.tv_detail_score)
        val tvCoords = findViewById<TextView>(R.id.tv_detail_coords)
        val tvStats = findViewById<TextView>(R.id.tv_detail_stats)
        val btnVisit = findViewById<MaterialButton>(R.id.btn_visit_now)
        val btnDelete = findViewById<MaterialButton>(R.id.btn_delete)

        tvTitle.text = title
        tvScore.text = "Score: $score"
        tvCoords.text = "Coordinates: $lat, $lon"
        tvStats.text = "Visits: $visits | Avg Distance: $dist"

        if (!image.isNullOrEmpty()) {
            Glide.with(this).load(image).centerCrop().into(ivImage)
        } else {
            ivImage.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        btnVisit.setOnClickListener {
            btnVisit.isEnabled = false
            Toast.makeText(this, "Initiating visit...", Toast.LENGTH_SHORT).show()

            GlobalScope.launch(Dispatchers.Main) {
                val loc = locationHelper.getCurrentLocation()
                val userLat = loc?.latitude ?: lat
                val userLon = loc?.longitude ?: lon

                val isOnline = isNetworkAvailable(this@LandmarkDetailActivity)

                viewModel.visitLandmark(id, title, userLat, userLon, isOnline) { result ->
                    runOnUiThread {
                        btnVisit.isEnabled = true
                        result.fold(
                            onSuccess = { response ->
                                Toast.makeText(this@LandmarkDetailActivity, response.message ?: "Visit request processed!", Toast.LENGTH_LONG).show()
                                if (response.jobId != null) {
                                    val workRequest = OneTimeWorkRequestBuilder<VisitWorker>()
                                        .setInputData(workDataOf("JOB_ID" to response.jobId, "VISIT_RECORD_ID" to System.currentTimeMillis()))
                                        .build()
                                    WorkManager.getInstance(this@LandmarkDetailActivity).enqueue(workRequest)
                                }
                                finish()
                            },
                            onFailure = { err ->
                                Toast.makeText(this@LandmarkDetailActivity, "Error: ${err.message}", Toast.LENGTH_LONG).show()
                            }
                        )
                    }
                }
            }
        }

        btnDelete.setOnClickListener {
            viewModel.deleteLandmark(id) { result ->
                runOnUiThread {
                    if (result.isSuccess) {
                        Toast.makeText(this, "Landmark deleted successfully", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this, "Failed to delete landmark", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun isNetworkAvailable(context: Context): Boolean {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}
