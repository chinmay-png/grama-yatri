package com.gramayatri.app.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.gramayatri.app.R
import com.gramayatri.app.databinding.FragmentLoginBinding
import com.gramayatri.app.viewmodel.LoginViewModel

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    private lateinit var vm: LoginViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        vm = ViewModelProvider(this)[LoginViewModel::class.java]

        vm.isLoggedIn.observe(viewLifecycleOwner) { loggedIn ->
            if (loggedIn == true) {
                findNavController().navigate(R.id.action_login_to_home)
            }
        }

        binding.continueBtn.setOnClickListener {
            val ok = vm.login(
                name = binding.nameEdit.text?.toString().orEmpty(),
                village = binding.villageEdit.text?.toString().orEmpty(),
            )
            if (!ok) Snackbar.make(binding.root, "Enter name and village", Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

