package com.example.bacaid2.ui.form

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
import com.example.bacaid2.data.entity.BukuEntity
import com.example.bacaid2.data.repository.BukuRepository
import com.example.bacaid2.databinding.FragmentFormBukuBinding
import com.example.bacaid2.ui.viewmodel.BukuViewModel
import com.example.bacaid2.ui.viewmodel.ViewModelFactory

class FormBukuFragment : Fragment() {
    private var _binding: FragmentFormBukuBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: BukuViewModel
    private var bukuId: Int = 0
    private var selectedImageUri: Uri? = null

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            Glide.with(this).load(it).into(binding.ivCoverPreview)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFormBukuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val database = AppDatabase.getDatabase(requireContext())
        val repository = BukuRepository(database.bukuDao())
        val factory = ViewModelFactory(bukuRepository = repository)
        viewModel = ViewModelProvider(this, factory)[BukuViewModel::class.java]

        bukuId = arguments?.getInt("bukuId") ?: 0
        if (bukuId != 0) {
            setupEditMode()
        }

        binding.cardSelectImage.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.btnSimpan.setOnClickListener {
            saveBuku()
        }
    }

    private fun setupEditMode() {
        binding.tvFormTitle.text = "Edit Buku"
        viewModel.getBukuById(bukuId).observe(viewLifecycleOwner) { buku ->
            buku?.let {
                binding.etJudul.setText(it.judul)
                binding.etPenulis.setText(it.penulis)
                binding.etTahun.setText(it.tahun.toString())
                binding.etStok.setText(it.stok.toString())
                binding.etDeskripsi.setText(it.deskripsi)
                if (it.coverImageUri != null) {
                    selectedImageUri = Uri.parse(it.coverImageUri)
                    Glide.with(this).load(selectedImageUri).into(binding.ivCoverPreview)
                }
            }
        }
    }

    private fun saveBuku() {
        val judul = binding.etJudul.text.toString()
        val penulis = binding.etPenulis.text.toString()
        val tahun = binding.etTahun.text.toString().toIntOrNull() ?: 0
        val stok = binding.etStok.text.toString().toIntOrNull() ?: 0
        val deskripsi = binding.etDeskripsi.text.toString()

        if (judul.isNotEmpty() && penulis.isNotEmpty() && tahun != 0) {
            val buku = BukuEntity(
                id = if (bukuId != 0) bukuId else 0,
                judul = judul,
                penulis = penulis,
                tahun = tahun,
                stok = stok,
                deskripsi = deskripsi,
                coverImageUri = selectedImageUri?.toString()
            )

            if (bukuId != 0) {
                viewModel.updateBuku(buku)
                Toast.makeText(requireContext(), "Buku berhasil diperbarui", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.insertBuku(buku)
                Toast.makeText(requireContext(), "Buku berhasil ditambahkan", Toast.LENGTH_SHORT).show()
            }
            findNavController().navigateUp()
        } else {
            Toast.makeText(requireContext(), "Harap lengkapi data", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}