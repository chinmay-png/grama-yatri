package com.gramayatri.app.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.gramayatri.app.R
import com.gramayatri.app.databinding.FragmentHomeBinding
import com.gramayatri.app.viewmodel.HomeViewModel

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var vm: HomeViewModel
    private lateinit var adapter: RoutesAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        vm = ViewModelProvider(this)[HomeViewModel::class.java]

        adapter = RoutesAdapter { route ->
            val args = Bundle().apply { 
                putString("routeId", route.routeId)
                putString("routeName", route.routeName)
            }
            findNavController().navigate(R.id.action_home_to_routeDetails, args)
        }

        binding.routesRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.routesRecycler.adapter = adapter

        binding.searchEdit.addTextChangedListener { text ->
            vm.setSearchQuery(text?.toString().orEmpty())
        }

        vm.routes.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }
    }

    override fun onStart() {
        super.onStart()
        vm.start()
    }

    override fun onStop() {
        vm.stop()
        super.onStop()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
