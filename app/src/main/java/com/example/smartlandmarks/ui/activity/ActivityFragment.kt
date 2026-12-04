package com.example.smartlandmarks.ui.activity

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.smartlandmarks.R
import com.example.smartlandmarks.ui.LandmarkViewModel

class ActivityFragment : Fragment() {

    private val viewModel: LandmarkViewModel by activityViewModels()
    private lateinit var adapter: VisitAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_activity, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_activity)
        val swipeRefresh = view.findViewById<SwipeRefreshLayout>(R.id.swipe_refresh_activity)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = VisitAdapter(emptyList())
        recyclerView.adapter = adapter

        viewModel.visits.observe(viewLifecycleOwner) { visits ->
            adapter.updateList(visits)
            swipeRefresh.isRefreshing = false
        }

        swipeRefresh.setOnRefreshListener {
            swipeRefresh.isRefreshing = false
        }

        return view
    }
}
