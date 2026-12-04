package com.example.smartlandmarks.ui.map

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.smartlandmarks.R
import com.example.smartlandmarks.data.model.Landmark
import com.example.smartlandmarks.ui.LandmarkViewModel
import com.example.smartlandmarks.ui.landmarks.LandmarkDetailActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

class MapFragment : Fragment() {

    private val viewModel: LandmarkViewModel by activityViewModels()
    private lateinit var mapView: MapView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_map, container, false)
        val mapWrapper = view.findViewById<FrameLayout>(R.id.map_wrapper)

        try {
            org.osmdroid.config.Configuration.getInstance().userAgentValue = "SmartLandmarksApp/1.0 (Android; CSE489)"

            mapView = MapView(requireContext()).apply {
                setTileSource(TileSourceFactory.WIKIMEDIA)
                setMultiTouchControls(true)
                setUseDataConnection(true)
                setTilesScaledToDpi(true)
                minZoomLevel = 3.0
                maxZoomLevel = 19.0
            }
            mapWrapper.addView(
                mapView,
                ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            )

            val mapController = mapView.controller
            mapController.setZoom(7.0)
            mapController.setCenter(GeoPoint(23.8103, 90.4125))
        } catch (e: Exception) {
            e.printStackTrace()
        }

        viewModel.landmarks.observe(viewLifecycleOwner) { landmarks ->
            updateMarkers(landmarks)
        }

        view.findViewById<FloatingActionButton>(R.id.fab_my_location).setOnClickListener {
            if (::mapView.isInitialized) {
                val mapController = mapView.controller
                mapController.setCenter(GeoPoint(23.8103, 90.4125))
                mapController.setZoom(12.0)
            }
        }

        return view
    }

    private fun updateMarkers(landmarks: List<Landmark>) {
        if (!::mapView.isInitialized) return
        mapView.overlays.clear()
        for (landmark in landmarks) {
            val lat = landmark.lat ?: continue
            val lon = landmark.lon ?: continue
            val marker = Marker(mapView)
            marker.position = GeoPoint(lat, lon)
            marker.title = landmark.title
            marker.snippet = "Score: ${landmark.score} | Visits: ${landmark.visitCount}"

            marker.setOnMarkerClickListener { m, _ ->
                m.showInfoWindow()
                val intent = Intent(requireContext(), LandmarkDetailActivity::class.java).apply {
                    putExtra("LANDMARK_ID", landmark.id)
                    putExtra("LANDMARK_TITLE", landmark.title)
                    putExtra("LANDMARK_LAT", landmark.lat)
                    putExtra("LANDMARK_LON", landmark.lon)
                    putExtra("LANDMARK_IMAGE", landmark.image)
                    putExtra("LANDMARK_SCORE", landmark.score)
                    putExtra("LANDMARK_VISITS", landmark.visitCount)
                    putExtra("LANDMARK_DIST", landmark.avgDistance ?: 0.0)
                }
                startActivity(intent)
                true
            }

            mapView.overlays.add(marker)
        }
        mapView.invalidate()
    }

    override fun onResume() {
        super.onResume()
        if (::mapView.isInitialized) {
            mapView.onResume()
        }
    }

    override fun onPause() {
        super.onPause()
        if (::mapView.isInitialized) {
            mapView.onPause()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        if (::mapView.isInitialized) {
            mapView.onDetach()
        }
    }
}
