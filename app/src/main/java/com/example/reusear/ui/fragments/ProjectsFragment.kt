package com.example.reusear.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.reusear.databinding.FragmentProjectsBinding
import com.example.reusear.ui.activities.ProjectDetailActivity
import com.example.reusear.ui.adapters.ProjectAdapter
import com.example.reusear.ui.viewmodels.ProjectViewModel
import com.google.android.material.tabs.TabLayout

class ProjectsFragment : Fragment() {

    private var _binding: FragmentProjectsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ProjectViewModel by viewModels()
    private lateinit var projectAdapter: ProjectAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProjectsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupTabs()
        observeAllProjects()
    }

    private fun setupRecyclerView() {
        projectAdapter = ProjectAdapter(
            onItemClick = { project ->
                val intent = Intent(requireContext(), ProjectDetailActivity::class.java)
                intent.putExtra("PROJECT_ID", project.id)
                startActivity(intent)
            },
            onFavoriteClick = { project ->
                viewModel.toggleFavorite(project.id, !project.isFavorite)
            }
        )

        binding.projectsRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = projectAdapter
        }
    }

    private fun setupTabs() {
        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> observeAllProjects()
                    1 -> observeFavoriteProjects()
                    2 -> observeCompletedProjects()
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }

    private fun observeAllProjects() {
        viewModel.allProjects.observe(viewLifecycleOwner) { projects ->
            projectAdapter.submitList(projects)
            updateEmptyView(projects.isEmpty())
        }
    }

    private fun observeFavoriteProjects() {
        viewModel.favoriteProjects.observe(viewLifecycleOwner) { projects ->
            projectAdapter.submitList(projects)
            updateEmptyView(projects.isEmpty())
        }
    }

    private fun observeCompletedProjects() {
        viewModel.completedProjects.observe(viewLifecycleOwner) { projects ->
            projectAdapter.submitList(projects)
            updateEmptyView(projects.isEmpty())
        }
    }

    private fun updateEmptyView(isEmpty: Boolean) {
        binding.emptyView.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.projectsRecyclerView.visibility = if (isEmpty) View.GONE else View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

