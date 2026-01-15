package com.example.bacaid2.ui.buku

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bacaid2.R
import com.example.bacaid2.data.database.AppDatabase
import com.example.bacaid2.data.repository.BukuRepository
import com.example.bacaid2.databinding.FragmentManageBukuBinding
import com.example.bacaid2.ui.adapter.AdminBukuAdapter
import com.example.bacaid2.ui.viewmodel.BukuViewModel
import com.example.bacaid2.ui.viewmodel.ViewModelFactory

class ManageBukuFragment : Fragment() {
    private var _binding: FragmentManageBukuBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: BukuViewModel
    private lateinit var adapter: AdminBukuAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentManageBukuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val database = AppDatabase.getDatabase(requireContext())
        val repository = BukuRepository(database.bukuDao())
        val factory = ViewModelFactory(bukuRepository = repository)
        viewModel = ViewModelProvider(this, factory)[BukuViewModel::class.java]

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = AdminBukuAdapter(
            onEdit = { buku ->
                val bundle = Bundle().apply {
                    putInt("bukuId", buku.id)
                }
                findNavController().navigate(R.id.action_manageBukuFragment_to_formBukuFragment, bundle)
            },
            onDelete = { buku ->
                showDeleteDialog(buku)
            }
        )
        binding.rvAdminBuku.layoutManager = LinearLayoutManager(requireContext())
        binding.rvAdminBuku.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.allBuku.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }
    }

    private fun showDeleteDialog(buku: com.example.bacaid2.data.entity.BukuEntity) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus Buku")
            .setMessage("Apakah Anda yakin ingin menghapus buku '${buku.judul}'?")
            .setPositiveButton("Hapus") { _, _ ->
                viewModel.deleteBuku(buku)
                Toast.makeText(requireContext(), "Buku berhasil dihapus", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}