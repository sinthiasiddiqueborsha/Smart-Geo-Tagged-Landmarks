package com.example.smartlandmarks.ui.landmarks

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.smartlandmarks.R
import com.example.smartlandmarks.data.model.Landmark
import com.example.smartlandmarks.ui.LandmarkViewModel
import com.google.android.material.button.MaterialButton

class LandmarksFragment : Fragment() {

    private val viewModel: LandmarkViewModel by activityViewModels()
    private lateinit var adapter: LandmarkAdapter
    private var allLandmarks: List<Landmark> = emptyList()
    private var currentQuery: String = ""
    private var sortAscending: Boolean = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_landmarks, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_landmarks)
        val swipeRefresh = view.findViewById<SwipeRefreshLayout>(R.id.swipe_refresh)
        val searchView = view.findViewById<SearchView>(R.id.search_view)
        val btnSort = view.findViewById<MaterialButton>(R.id.btn_sort_score)
        val btnClear = view.findViewById<MaterialButton>(R.id.btn_clear_filter)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = LandmarkAdapter(emptyList()) { landmark ->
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
        }
        recyclerView.adapter = adapter

        viewModel.landmarks.observe(viewLifecycleOwner) { landmarks ->
            allLandmarks = landmarks
            filterAndSort()
            swipeRefresh.isRefreshing = false
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) { msg ->
            if (!msg.isNullOrEmpty()) {
                android.widget.Toast.makeText(requireContext(), msg, android.widget.Toast.LENGTH_LONG).show()
            }
        }

        swipeRefresh.setOnRefreshListener {
            viewModel.refreshLandmarks()
        }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                currentQuery = query ?: ""
                filterAndSort()
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                currentQuery = newText ?: ""
                filterAndSort()
                return true
            }
        })

        btnSort.setOnClickListener {
            sortAscending = !sortAscending
            btnSort.text = if (sortAscending) "Score: Low to High" else "Score: High to Low"
            filterAndSort()
        }

        btnClear.setOnClickListener {
            searchView.setQuery("", false)
            currentQuery = ""
            sortAscending = false
            btnSort.text = getString(R.string.sort_by_score)
            filterAndSort()
        }

        return view
    }

    private fun filterAndSort() {
        var filtered = allLandmarks.filter {
            it.title?.contains(currentQuery, ignoreCase = true) == true
        }
        filtered = if (sortAscending) {
            filtered.sortedBy { it.score }
        } else {
            filtered.sortedByDescending { it.score }
        }
        adapter.updateList(filtered)
    }
}
