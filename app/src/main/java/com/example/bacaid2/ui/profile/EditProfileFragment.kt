package com.example.bacaid2.ui.profile

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.bacaid2.data.database.AppDatabase
import com.example.bacaid2.data.entity.UserEntity
import com.example.bacaid2.data.repository.UserRepository
import com.example.bacaid2.databinding.FragmentEditProfileBinding
import com.example.bacaid2.ui.viewmodel.AuthViewModel
import com.example.bacaid2.ui.viewmodel.ViewModelFactory

class EditProfileFragment : Fragment() {
    private var _binding: FragmentEditProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: AuthViewModel
    private var currentUser: UserEntity? = null
    private var selectedImageUri: Uri? = null

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            selectedImageUri = it
            Glide.with(this).load(it).circleCrop().into(binding.ivEditProfile)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val database = AppDatabase.getDatabase(requireContext())
        val repository = UserRepository(database.userDao())
        val factory = ViewModelFactory(userRepository = repository)
        viewModel = ViewModelProvider(this, factory)[AuthViewModel::class.java]

        viewModel.getUserById(1).observe(viewLifecycleOwner) { user ->
            if (currentUser == null) {
                currentUser = user
                user?.let {
                    binding.etNama.setText(it.nama)
                    binding.etBirthday.setText(it.birthday)
                    binding.etGender.setText(it.gender)
                    if (it.fotoProfile != null) {
                        selectedImageUri = Uri.parse(it.fotoProfile)
                        Glide.with(this).load(selectedImageUri).circleCrop().into(binding.ivEditProfile)
                    }
                }
            }
        }

        binding.cardEditPhoto.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.btnSaveProfile.setOnClickListener {
            saveChanges()
        }
    }

    private fun saveChanges() {
        val user = currentUser ?: return
        val updatedUser = user.copy(
            nama = binding.etNama.text.toString(),
            birthday = binding.etBirthday.text.toString(),
            gender = binding.etGender.text.toString(),
            fotoProfile = selectedImageUri?.toString()
        )

        viewModel.updateUser(updatedUser)
        Toast.makeText(requireContext(), "Profile updated!", Toast.LENGTH_SHORT).show()
        findNavController().navigateUp()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}