package com.example.bacaid2.ui.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.bacaid2.R
import com.example.bacaid2.data.entity.PeminjamanWithBuku
import com.example.bacaid2.databinding.ItemPeminjamanBinding

class PeminjamanAdapter : ListAdapter<PeminjamanWithBuku, PeminjamanAdapter.PeminjamanViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PeminjamanViewHolder {
        val binding = ItemPeminjamanBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PeminjamanViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PeminjamanViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PeminjamanViewHolder(private val binding: ItemPeminjamanBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: PeminjamanWithBuku) {
            val peminjaman = item.peminjaman
            val buku = item.buku
            
            binding.tvJudulBuku.text = buku.judul
            binding.tvTanggal.text = "Tgl Pinjam: ${peminjaman.tanggalPinjam}"
            binding.tvStatus.text = peminjaman.status.uppercase()
            
            if (buku.coverImageUri != null) {
                Glide.with(binding.ivBukuCover.context)
                    .load(Uri.parse(buku.coverImageUri))
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .into(binding.ivBukuCover)
            } else {
                binding.ivBukuCover.setImageResource(android.R.drawable.ic_menu_gallery)
            }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<PeminjamanWithBuku>() {
        override fun areItemsTheSame(oldItem: PeminjamanWithBuku, newItem: PeminjamanWithBuku): Boolean {
            return oldItem.peminjaman.idPeminjaman == newItem.peminjaman.idPeminjaman
        }

        override fun areContentsTheSame(oldItem: PeminjamanWithBuku, newItem: PeminjamanWithBuku): Boolean {
            return oldItem == newItem
        }
    }
}