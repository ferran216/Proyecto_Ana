package com.example.reusear.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.reusear.databinding.FragmentProfileBinding
import com.example.reusear.data.database.AppDatabase
import com.example.reusear.ui.viewmodels.BadgeViewModel
import com.example.reusear.ui.viewmodels.CommunityViewModel
import com.example.reusear.ui.viewmodels.ProjectViewModel
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val projectViewModel: ProjectViewModel by viewModels()
    private val communityViewModel: CommunityViewModel by viewModels()
    private val badgeViewModel: BadgeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadStatistics()
    }

    private fun loadStatistics() {
        lifecycleScope.launch {
            val database = AppDatabase.getDatabase(requireContext())

            // Projects completed
            val completedCount = database.projectDao().getCompletedCount()
            binding.projectsCompletedValue.text = completedCount.toString()

            // Items shared
            val sharedCount = database.communityItemDao().getOfferedCount()
            binding.itemsSharedValue.text = sharedCount.toString()

            // Total points (10 puntos por proyecto completado + 5 por objeto compartido)
            val totalPoints = (completedCount * 10) + (sharedCount * 5)
            binding.totalPointsValue.text = totalPoints.toString()

            // CO2 saved (estimación: 2kg por proyecto completado)
            val co2Saved = completedCount * 2.0
            binding.co2SavedValue.text = String.format("%.1f kg", co2Saved)

            // Current streak (simulado)
            binding.currentStreakValue.text = "0 días"
            binding.longestStreakValue.text = "0 días"

            // Badges count
            val badgesCount = database.badgeDao().getUnlockedCount()
            binding.badgesCount.text = "$badgesCount insignias desbloqueadas"
        }
    }

    override fun onResume() {
        super.onResume()
        // Reload statistics when returning to this fragment
        loadStatistics()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

