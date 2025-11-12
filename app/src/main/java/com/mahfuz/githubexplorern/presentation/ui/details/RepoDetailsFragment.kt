// app/src/main/java/com/mahfuz/githubexplorern/presentation/ui/details/RepoDetailsFragment.kt
package com.mahfuz.githubexplorern.presentation.ui.details

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CircleCrop
import com.google.android.material.chip.Chip
import com.mahfuz.githubexplorern.databinding.FragmentRepoDetailsBinding
import com.mahfuz.githubexplorern.domain.model.Repo
import java.text.SimpleDateFormat
import java.util.*

class RepoDetailsFragment : Fragment() {

    private var _binding: FragmentRepoDetailsBinding? = null
    private val binding get() = _binding!!
    private val args: RepoDetailsFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRepoDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val repo = args.repo

        // Avatar
        Glide.with(this)
            .load(repo.ownerAvatar)
            .transform(CircleCrop())
            .into(binding.ivAvatar)

        // Name & Owner
        binding.tvFullName.text = repo.fullName
        binding.tvOwner.text = "by ${repo.ownerLogin}"

        // Description
        if (repo.description.isNullOrBlank()) {
            binding.tvDescription.visibility = View.GONE
        } else {
            binding.tvDescription.text = repo.description
        }

        // Stats
        addStatChip("Stars", repo.stargazersCount.toString())
        addStatChip("Forks", repo.forksCount.toString())
        addStatChip("Watchers", repo.watchersCount.toString())
        addStatChip("Issues", repo.openIssuesCount.toString())
        addStatChip("Size", "${repo.size} KB")
        addStatChip("Private", if (repo.isPrivate) "Yes" else "No")

        // Metadata
        repo.language?.let { addMetadata("Language", it) }
        addMetadata("Created", formatDate(repo.createdAt))
        repo.updatedAt?.let { addMetadata("Updated", formatDate(it)) }
        repo.pushedAt?.let { addMetadata("Pushed", formatDate(it)) }
        addMetadata("Forked", if (repo.isFork) "Yes" else "No")

        // Open in GitHub
        binding.btnOpenGithub.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(repo.htmlUrl))
            startActivity(intent)
        }
    }

    private fun addStatChip(label: String, value: String) {
        val chip = Chip(requireContext()).apply {
            text = "$value $label"
            setTextColor(requireContext().getColor(android.R.color.white))
            chipBackgroundColor = requireContext().getColorStateList(com.google.android.material.R.color.material_dynamic_primary50)
        }
        binding.gridStats.addView(chip)
    }

    private fun addMetadata(label: String, value: String) {
        val textView = com.google.android.material.textview.MaterialTextView(requireContext()).apply {
            text = "$label: $value"
            setTextAppearance(com.google.android.material.R.style.TextAppearance_Material3_BodyMedium)
            setPadding(0, 8, 0, 8)
        }
        binding.layoutMetadata.addView(textView)
    }

    private fun formatDate(date: String): String {
        return try {
            val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
            val formatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
            val d = parser.parse(date)
            formatter.format(d!!)
        } catch (e: Exception) {
            date.substring(0, 10)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}