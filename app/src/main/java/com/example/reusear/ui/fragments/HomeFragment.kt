package com.example.reusear.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.reusear.databinding.FragmentHomeBinding
import com.example.reusear.data.database.AppDatabase
import com.example.reusear.ui.activities.AddCommunityItemActivity
import com.example.reusear.ui.activities.ProjectDetailActivity
import com.example.reusear.ui.adapters.ProjectAdapter
import com.example.reusear.ui.viewmodels.ProjectViewModel
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val projectViewModel: ProjectViewModel by viewModels()
    private lateinit var projectAdapter: ProjectAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupButtons()
        loadStatistics()
        observeProjects()
    }

    private fun setupRecyclerView() {
        projectAdapter = ProjectAdapter(
            onItemClick = { project ->
                val intent = Intent(requireContext(), ProjectDetailActivity::class.java)
                intent.putExtra("PROJECT_ID", project.id)
                startActivity(intent)
            },
            onFavoriteClick = { project ->
                projectViewModel.toggleFavorite(project.id, !project.isFavorite)
            }
        )

        binding.recentProjectsRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = projectAdapter
        }
    }

    private fun setupButtons() {
        binding.exploreProjectsButton.setOnClickListener {
            // Navigate to projects fragment
            requireActivity().findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(
                com.example.reusear.R.id.bottom_navigation
            ).selectedItemId = com.example.reusear.R.id.navigation_projects
        }

        binding.addItemButton.setOnClickListener {
            val intent = Intent(requireContext(), AddCommunityItemActivity::class.java)
            startActivity(intent)
        }
    }

    private fun loadStatistics() {
        lifecycleScope.launch {
            val database = AppDatabase.getDatabase(requireContext())

            // Projects completed
            val completedCount = database.projectDao().getCompletedCount()
            binding.projectsCompletedCount.text = completedCount.toString()

            // Items shared
            val sharedCount = database.communityItemDao().getOfferedCount()
            binding.itemsSharedCount.text = sharedCount.toString()

            // CO2 saved (estimación: 2kg por proyecto completado)
            val co2Saved = completedCount * 2.0
            binding.co2SavedCount.text = String.format("%.1f", co2Saved)

            // Current streak (simulado)
            binding.currentStreakCount.text = "0"
        }
    }

    private fun observeProjects() {
        projectViewModel.allProjects.observe(viewLifecycleOwner) { projects ->
            // Show only first 3 projects as "recent"
            projectAdapter.submitList(projects.take(3))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

