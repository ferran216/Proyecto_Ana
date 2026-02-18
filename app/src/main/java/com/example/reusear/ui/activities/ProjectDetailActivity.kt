package com.example.reusear.ui.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.reusear.R
import com.example.reusear.databinding.ActivityProjectDetailBinding
import com.example.reusear.data.models.DifficultyLevel
import com.example.reusear.ui.viewmodels.ProjectViewModel
import kotlinx.coroutines.launch

class ProjectDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProjectDetailBinding
    private val viewModel: ProjectViewModel by viewModels()
    private var projectId: Long = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProjectDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        projectId = intent.getLongExtra("PROJECT_ID", -1)

        if (projectId != -1L) {
            loadProjectDetails()
        } else {
            finish()
        }
    }

    private fun loadProjectDetails() {
        lifecycleScope.launch {
            viewModel.allProjects.observe(this@ProjectDetailActivity) { projects ->
                val project = projects.find { it.id == projectId }
                project?.let {
                    binding.apply {
                        projectTitle.text = it.title
                        projectDescription.text = it.description
                        projectDifficulty.text = when (it.difficulty) {
                            DifficultyLevel.EASY -> getString(R.string.easy)
                            DifficultyLevel.MEDIUM -> getString(R.string.medium)
                            DifficultyLevel.HARD -> getString(R.string.hard)
                        }
                        projectTime.text = "${it.estimatedTime} ${getString(R.string.minutes)}"
                        projectCategory.text = it.category

                        // Materials list
                        materialsList.text = it.materials.joinToString("\n") { material ->
                            "• $material"
                        }

                        // Steps list
                        stepsList.text = it.steps.mapIndexed { index, step ->
                            "${index + 1}. $step"
                        }.joinToString("\n\n")

                        // Update buttons
                        updateButtons(it.isCompleted, it.isFavorite)

                        // Button listeners
                        toggleCompletedButton.setOnClickListener { _ ->
                            viewModel.toggleCompleted(projectId, !it.isCompleted)
                            if (!it.isCompleted) {
                                Toast.makeText(
                                    this@ProjectDetailActivity,
                                    R.string.project_completed_message,
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }

                        toggleFavoriteButton.setOnClickListener { _ ->
                            viewModel.toggleFavorite(projectId, !it.isFavorite)
                        }
                    }
                }
            }
        }
    }

    private fun updateButtons(isCompleted: Boolean, isFavorite: Boolean) {
        binding.apply {
            toggleCompletedButton.text = if (isCompleted) {
                getString(R.string.mark_uncompleted)
            } else {
                getString(R.string.mark_completed)
            }

            toggleFavoriteButton.text = if (isFavorite) {
                getString(R.string.remove_from_favorites)
            } else {
                getString(R.string.add_to_favorites)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

