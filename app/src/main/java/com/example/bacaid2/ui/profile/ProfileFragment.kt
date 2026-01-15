package com.example.bacaid2.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.bacaid2.R
import com.example.bacaid2.data.database.AppDatabase
import com.example.bacaid2.data.repository.UserRepository
import com.example.bacaid2.databinding.FragmentProfileBinding
import com.example.bacaid2.ui.viewmodel.AuthViewModel
import com.example.bacaid2.ui.viewmodel.ViewModelFactory

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: AuthViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val database = AppDatabase.getDatabase(requireContext())
        val repository = UserRepository(database.userDao())
        val factory = ViewModelFactory(userRepository = repository)
        viewModel = ViewModelProvider(this, factory)[AuthViewModel::class.java]

        // Simulasi ID User 1
        viewModel.getUserById(1).observe(viewLifecycleOwner) { user ->
            user?.let {
                binding.tvName.text = it.nama
                binding.tvBirthday.text = it.birthday ?: "Set birthday"
                binding.tvGender.text = it.gender ?: "Set gender"
                
                // Menampilkan foto profil jika tersedia
                if (it.fotoProfile != null) {
                    Glide.with(this)
                        .load(it.fotoProfile)
                        .circleCrop()
                        .into(binding.ivProfile)
                } else {
                    binding.ivProfile.setImageResource(R.drawable.ic_profile)
                }
            }
        }

        // Navigasi ke Edit Profile saat baris diklik
        val editAction = {
            findNavController().navigate(R.id.action_profileFragment_to_editProfileFragment)
        }

        binding.rowName.setOnClickListener { editAction() }
        binding.rowBirthday.setOnClickListener { editAction() }
        binding.rowGender.setOnClickListener { editAction() }
        binding.rowPhoto.setOnClickListener { editAction() }

        binding.btnLogout.setOnClickListener {
            findNavController().navigate(R.id.loginFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}