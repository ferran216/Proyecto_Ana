package com.example.reusear.ui.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.reusear.data.database.AppDatabase
import com.example.reusear.data.models.Badge
import com.example.reusear.data.repository.ReUseARRepository
import kotlinx.coroutines.launch

class BadgeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ReUseARRepository
    val allBadges: LiveData<List<Badge>>
    val unlockedBadges: LiveData<List<Badge>>

    init {
        val database = AppDatabase.getDatabase(application)
        repository = ReUseARRepository(
            database.projectDao(),
            database.communityItemDao(),
            database.badgeDao()
        )
        allBadges = repository.allBadges
        unlockedBadges = repository.unlockedBadges
    }

    fun updateBadgeProgress(badgeId: Long, progress: Int) = viewModelScope.launch {
        repository.updateBadgeProgress(badgeId, progress)
    }

    fun checkAndUnlockBadges() = viewModelScope.launch {
        repository.checkAndUnlockBadges()
    }
}

