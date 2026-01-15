package com.example.bacaid2.ui.home

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.bacaid2.R
import com.example.bacaid2.data.database.AppDatabase
import com.example.bacaid2.data.repository.BukuRepository
import com.example.bacaid2.databinding.FragmentHomeBinding
import com.example.bacaid2.ui.adapter.BukuAdapter
import com.example.bacaid2.ui.viewmodel.BukuViewModel
import com.example.bacaid2.ui.viewmodel.ViewModelFactory

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: BukuViewModel
    private lateinit var adapter: BukuAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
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
        setupSearch()
    }

    private fun setupRecyclerView() {
        adapter = BukuAdapter { buku ->
            val bundle = Bundle().apply {
                putInt("bukuId", buku.id)
            }
            findNavController().navigate(R.id.action_homeFragment_to_detailBukuFragment, bundle)
        }
        binding.rvBuku.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvBuku.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.allBuku.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }

        viewModel.searchResult.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString()
                if (query.isNotEmpty()) {
                    viewModel.searchBuku(query)
                } else {
                    viewModel.allBuku.value?.let { adapter.submitList(it) }
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}