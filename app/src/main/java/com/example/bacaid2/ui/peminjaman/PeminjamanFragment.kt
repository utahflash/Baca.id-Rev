package com.example.bacaid2.ui.peminjaman

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bacaid2.data.database.AppDatabase
import com.example.bacaid2.data.repository.PeminjamanRepository
import com.example.bacaid2.databinding.FragmentPeminjamanBinding
import com.example.bacaid2.ui.adapter.PeminjamanAdapter
import com.example.bacaid2.ui.viewmodel.PeminjamanViewModel
import com.example.bacaid2.ui.viewmodel.ViewModelFactory

class PeminjamanFragment : Fragment() {
    private var _binding: FragmentPeminjamanBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PeminjamanViewModel
    private lateinit var adapter: PeminjamanAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPeminjamanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val database = AppDatabase.getDatabase(requireContext())
        val repository = PeminjamanRepository(database.peminjamanDao())
        val factory = ViewModelFactory(peminjamanRepository = repository)
        viewModel = ViewModelProvider(this, factory)[PeminjamanViewModel::class.java]

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = PeminjamanAdapter()
        binding.rvPeminjaman.layoutManager = LinearLayoutManager(requireContext())
        binding.rvPeminjaman.adapter = adapter
    }

    private fun observeViewModel() {
        // userId 1 adalah user simulasi yang kita pakai di DetailBukuFragment
        viewModel.getPeminjamanWithBukuByUser(1).observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}