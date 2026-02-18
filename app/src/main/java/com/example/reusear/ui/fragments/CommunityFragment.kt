package com.example.reusear.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.reusear.databinding.FragmentCommunityBinding
import com.example.reusear.ui.activities.AddCommunityItemActivity
import com.example.reusear.ui.activities.CommunityItemDetailActivity
import com.example.reusear.ui.adapters.CommunityAdapter
import com.example.reusear.ui.viewmodels.CommunityViewModel
import com.google.android.material.tabs.TabLayout

class CommunityFragment : Fragment() {

    private var _binding: FragmentCommunityBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CommunityViewModel by viewModels()
    private lateinit var communityAdapter: CommunityAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCommunityBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupTabs()
        setupFab()
        observeOfferedItems()
    }

    private fun setupRecyclerView() {
        communityAdapter = CommunityAdapter { item ->
            val intent = Intent(requireContext(), CommunityItemDetailActivity::class.java)
            intent.putExtra("ITEM_ID", item.id)
            startActivity(intent)
        }

        binding.communityRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = communityAdapter
        }
    }

    private fun setupTabs() {
        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> observeOfferedItems()
                    1 -> observeRequestedItems()
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }

    private fun setupFab() {
        binding.fabAddItem.setOnClickListener {
            val intent = Intent(requireContext(), AddCommunityItemActivity::class.java)
            startActivity(intent)
        }
    }

    private fun observeOfferedItems() {
        viewModel.offeredItems.observe(viewLifecycleOwner) { items ->
            communityAdapter.submitList(items)
            updateEmptyView(items.isEmpty())
        }
    }

    private fun observeRequestedItems() {
        viewModel.requestedItems.observe(viewLifecycleOwner) { items ->
            communityAdapter.submitList(items)
            updateEmptyView(items.isEmpty())
        }
    }

    private fun updateEmptyView(isEmpty: Boolean) {
        binding.emptyView.visibility = if (isEmpty) View.VISIBLE else View.GONE
        binding.communityRecyclerView.visibility = if (isEmpty) View.GONE else View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

