package com.gramayatri.app.ui.route

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.gramayatri.app.databinding.FragmentRouteDetailsBinding
import com.gramayatri.app.utils.Prefs

class RouteDetailsFragment : Fragment() {
    private var _binding: FragmentRouteDetailsBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: StopsAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRouteDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = StopsAdapter()
        binding.stopsRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.stopsRecycler.adapter = adapter

        // Temporary static timeline until Firebase route+stops is wired.
        val rows = listOf(
            StopTimelineRow("tumakuru", "Tumakuru", isCurrent = false, metaText = "Start", isFirst = true, isLast = false),
            StopTimelineRow("kora", "Kora", isCurrent = false, metaText = "ETA: --", isFirst = false, isLast = false),
            StopTimelineRow("kallambella", "Kallambella", isCurrent = true, metaText = "Current bus position (sample)", isFirst = false, isLast = false),
            StopTimelineRow("sira", "Sira", isCurrent = false, metaText = "ETA: 15 mins (sample)", isFirst = false, isLast = true),
        )
        adapter.submitList(rows)

        val routeId = arguments?.getString("routeId").orEmpty()
        binding.title.text = if (routeId.isNotBlank()) "Route: $routeId" else "Route details"

        val prefs = Prefs(requireContext())
        val reporter = prefs.getUserName().orEmpty()
        val village = prefs.getUserVillage().orEmpty()

        binding.onBusBtn.setOnClickListener {
            Snackbar.make(binding.root, "Ping: On the bus (by $reporter, $village)", Snackbar.LENGTH_SHORT).show()
        }
        binding.passedMeBtn.setOnClickListener {
            Snackbar.make(binding.root, "Ping: Passed me (by $reporter, $village)", Snackbar.LENGTH_SHORT).show()
        }
        binding.reachedStopBtn.setOnClickListener {
            Snackbar.make(binding.root, "Ping: Reached stop (by $reporter, $village)", Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

