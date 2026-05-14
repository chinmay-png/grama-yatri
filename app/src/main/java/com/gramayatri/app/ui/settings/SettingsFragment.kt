package com.gramayatri.app.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.snackbar.Snackbar
import com.gramayatri.app.databinding.FragmentSettingsBinding
import com.gramayatri.app.utils.AppTheme
import com.gramayatri.app.viewmodel.SettingsViewModel

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private lateinit var vm: SettingsViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        vm = ViewModelProvider(this)[SettingsViewModel::class.java]

        vm.darkMode.observe(viewLifecycleOwner) { enabled ->
            binding.darkModeSwitch.isChecked = enabled == true
        }

        binding.saveBtn.setOnClickListener {
            vm.setDarkMode(binding.darkModeSwitch.isChecked)
            AppTheme.applyFromPrefs(requireContext())
            Snackbar.make(binding.root, "Saved", Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

