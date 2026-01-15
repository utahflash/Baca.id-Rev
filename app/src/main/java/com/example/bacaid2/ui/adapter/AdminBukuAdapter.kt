package com.example.bacaid2.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.bacaid2.data.entity.BukuEntity
import com.example.bacaid2.databinding.ItemAdminBukuBinding

class AdminBukuAdapter(
    private val onEdit: (BukuEntity) -> Unit,
    private val onDelete: (BukuEntity) -> Unit
) : ListAdapter<BukuEntity, AdminBukuAdapter.AdminBukuViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdminBukuViewHolder {
        val binding = ItemAdminBukuBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return AdminBukuViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AdminBukuViewHolder, position: Int) {
        val buku = getItem(position)
        holder.bind(buku)
    }

    inner class AdminBukuViewHolder(private val binding: ItemAdminBukuBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(buku: BukuEntity) {
            binding.tvJudul.text = buku.judul
            binding.tvPenulis.text = buku.penulis
            binding.tvStok.text = "Stok: ${buku.stok}"
            
            Glide.with(binding.ivCover.context)
                .load(buku.coverImageUri)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivCover)

            binding.btnEdit.setOnClickListener { onEdit(buku) }
            binding.btnDelete.setOnClickListener { onDelete(buku) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<BukuEntity>() {
        override fun areItemsTheSame(oldItem: BukuEntity, newItem: BukuEntity): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: BukuEntity, newItem: BukuEntity): Boolean {
            return oldItem == newItem
        }
    }
}