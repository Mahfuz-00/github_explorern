package com.mahfuz.githubexplorern.presentation.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.mahfuz.githubexplorern.databinding.ItemRepoBinding
import com.mahfuz.githubexplorern.domain.model.Repo

class RepoAdapter(
    private val onClick: (Repo) -> Unit
) : ListAdapter<Repo, RepoAdapter.VH>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemRepoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding, onClick)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }

    class VH(
        private val binding: ItemRepoBinding,
        private val onClick: (Repo) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(repo: Repo) {
            binding.tvName.text = repo.name
            binding.tvDesc.text = repo.description ?: "No description"
            binding.tvLang.text = repo.language ?: "—"
            binding.tvStars.text = repo.stargazersCount.toString()
            binding.tvForks.text = repo.forksCount.toString()

            binding.root.setOnClickListener { onClick(repo) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Repo>() {
        override fun areItemsTheSame(old: Repo, new: Repo) = old.id == new.id
        override fun areContentsTheSame(old: Repo, new: Repo) = old == new
    }
}