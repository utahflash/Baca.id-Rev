package com.example.bacaid2.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.bacaid2.data.entity.BukuEntity
import com.example.bacaid2.databinding.ItemBukuGridBinding

class BukuAdapter(private val onClick: (BukuEntity) -> Unit) :
    ListAdapter<BukuEntity, BukuAdapter.BukuViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BukuViewHolder {
        val binding = ItemBukuGridBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return BukuViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BukuViewHolder, position: Int) {
        val buku = getItem(position)
        holder.bind(buku)
    }

    inner class BukuViewHolder(private val binding: ItemBukuGridBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(buku: BukuEntity) {
            binding.tvJudul.text = buku.judul
            binding.tvPenulis.text = buku.penulis
            Glide.with(binding.ivCover.context)
                .load(buku.coverImageUri)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivCover)
            
            binding.root.setOnClickListener { onClick(buku) }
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