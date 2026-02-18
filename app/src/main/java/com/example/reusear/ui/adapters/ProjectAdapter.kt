package com.example.reusear.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.reusear.data.models.DifficultyLevel
import com.example.reusear.data.models.UpcyclingProject
import com.example.reusear.databinding.ItemProjectBinding

class ProjectAdapter(
    private val onItemClick: (UpcyclingProject) -> Unit,
    private val onFavoriteClick: (UpcyclingProject) -> Unit
) : ListAdapter<UpcyclingProject, ProjectAdapter.ProjectViewHolder>(ProjectDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProjectViewHolder {
        val binding = ItemProjectBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProjectViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProjectViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ProjectViewHolder(
        private val binding: ItemProjectBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(project: UpcyclingProject) {
            binding.apply {
                projectTitle.text = project.title
                projectDescription.text = project.description
                projectDifficulty.text = when (project.difficulty) {
                    DifficultyLevel.EASY -> "Fácil"
                    DifficultyLevel.MEDIUM -> "Medio"
                    DifficultyLevel.HARD -> "Difícil"
                }
                projectTime.text = "${project.estimatedTime} min"
                projectCategory.text = project.category

                favoriteButton.setImageResource(
                    if (project.isFavorite)
                        android.R.drawable.star_big_on
                    else
                        android.R.drawable.star_big_off
                )

                if (project.isCompleted) {
                    completedBadge.visibility = android.view.View.VISIBLE
                } else {
                    completedBadge.visibility = android.view.View.GONE
                }

                root.setOnClickListener { onItemClick(project) }
                favoriteButton.setOnClickListener { onFavoriteClick(project) }
            }
        }
    }

    class ProjectDiffCallback : DiffUtil.ItemCallback<UpcyclingProject>() {
        override fun areItemsTheSame(oldItem: UpcyclingProject, newItem: UpcyclingProject): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: UpcyclingProject, newItem: UpcyclingProject): Boolean {
            return oldItem == newItem
        }
    }
}

