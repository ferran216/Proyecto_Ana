package com.example.reusear.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.example.reusear.databinding.FragmentBadgesBinding
import com.example.reusear.ui.adapters.BadgeAdapter
import com.example.reusear.ui.viewmodels.BadgeViewModel

class BadgesFragment : Fragment() {

    private var _binding: FragmentBadgesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: BadgeViewModel by viewModels()
    private lateinit var badgeAdapter: BadgeAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBadgesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeBadges()
    }

    private fun setupRecyclerView() {
        badgeAdapter = BadgeAdapter()

        binding.badgesRecyclerView.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = badgeAdapter
        }
    }

    private fun observeBadges() {
        viewModel.allBadges.observe(viewLifecycleOwner) { badges ->
            badgeAdapter.submitList(badges)
            updateEmptyView(badges.isEmpty())
        }
    }

    private fun updateEmptyView(isEmpty: Boolean) {
        binding.emptyView.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.badgesRecyclerView.visibility = if (isEmpty) View.GONE else View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

