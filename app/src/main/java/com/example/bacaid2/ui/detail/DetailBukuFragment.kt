package com.example.bacaid2.ui.detail

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.bacaid2.R
import com.example.bacaid2.data.database.AppDatabase
import com.example.bacaid2.data.entity.BukuEntity
import com.example.bacaid2.data.entity.PeminjamanEntity
import com.example.bacaid2.data.repository.BukuRepository
import com.example.bacaid2.data.repository.PeminjamanRepository
import com.example.bacaid2.databinding.FragmentDetailBukuBinding
import com.example.bacaid2.ui.viewmodel.BukuViewModel
import com.example.bacaid2.ui.viewmodel.PeminjamanViewModel
import com.example.bacaid2.ui.viewmodel.ViewModelFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DetailBukuFragment : Fragment() {
    private var _binding: FragmentDetailBukuBinding? = null
    private val binding get() = _binding!!
    private lateinit var bukuViewModel: BukuViewModel
    private lateinit var peminjamanViewModel: PeminjamanViewModel
    private var currentBuku: BukuEntity? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBukuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val bukuId = arguments?.getInt("bukuId") ?: return

        val database = AppDatabase.getDatabase(requireContext())
        
        val bukuRepository = BukuRepository(database.bukuDao())
        val bukuFactory = ViewModelFactory(bukuRepository = bukuRepository)
        bukuViewModel = ViewModelProvider(this, bukuFactory)[BukuViewModel::class.java]

        val peminjamanRepository = PeminjamanRepository(database.peminjamanDao())
        val peminjamanFactory = ViewModelFactory(peminjamanRepository = peminjamanRepository)
        peminjamanViewModel = ViewModelProvider(this, peminjamanFactory)[PeminjamanViewModel::class.java]

        bukuViewModel.getBukuById(bukuId).observe(viewLifecycleOwner) { buku ->
            currentBuku = buku
            buku?.let { book ->
                binding.tvJudul.text = book.judul
                binding.tvPenulis.text = book.penulis
                binding.tvTahun.text = book.tahun.toString()
                binding.tvStok.text = "Stok: ${book.stok}"
                binding.tvDeskripsi.text = book.deskripsi 

                if (book.coverImageUri != null) {
                    Glide.with(this)
                        .load(Uri.parse(book.coverImageUri))
                        .placeholder(android.R.drawable.ic_menu_gallery)
                        .into(binding.ivCover)
                } else {
                    binding.ivCover.setImageResource(android.R.drawable.ic_menu_gallery)
                }

                binding.btnPinjam.setOnClickListener {
                    if (book.stok > 0) {
                        simpanPeminjaman(book)
                    } else {
                        Toast.makeText(requireContext(), "Stok buku habis", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun simpanPeminjaman(buku: BukuEntity) {
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        val tanggalPinjam = sdf.format(Date())

        val peminjaman = PeminjamanEntity(
            userId = 1, 
            bukuId = buku.id,
            tanggalPinjam = tanggalPinjam,
            tanggalKembali = null,
            status = "Dipinjam"
        )

        // 1. Simpan data peminjaman
        peminjamanViewModel.pinjamBuku(peminjaman)
        
        // 2. Kurangi stok buku
        val updatedBuku = buku.copy(stok = buku.stok - 1)
        bukuViewModel.updateBuku(updatedBuku)

        Toast.makeText(requireContext(), "Buku berhasil dipinjam!", Toast.LENGTH_SHORT).show()
        findNavController().navigate(R.id.peminjamanFragment)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}