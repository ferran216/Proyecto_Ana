package com.example.reusear.ui.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.reusear.data.database.AppDatabase
import com.example.reusear.data.models.CommunityItem
import com.example.reusear.data.repository.ReUseARRepository
import kotlinx.coroutines.launch

class CommunityViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ReUseARRepository
    val allItems: LiveData<List<CommunityItem>>
    val offeredItems: LiveData<List<CommunityItem>>
    val requestedItems: LiveData<List<CommunityItem>>

    init {
        val database = AppDatabase.getDatabase(application)
        repository = ReUseARRepository(
            database.projectDao(),
            database.communityItemDao(),
            database.badgeDao()
        )
        allItems = repository.allCommunityItems
        offeredItems = repository.offeredItems
        requestedItems = repository.requestedItems
    }

    fun insertItem(item: CommunityItem) = viewModelScope.launch {
        repository.insertCommunityItem(item)
        repository.checkAndUnlockBadges()
    }

    fun updateItem(item: CommunityItem) = viewModelScope.launch {
        repository.updateCommunityItem(item)
    }

    fun deleteItem(item: CommunityItem) = viewModelScope.launch {
        repository.deleteCommunityItem(item)
    }

    fun getItemsByCategory(category: String): LiveData<List<CommunityItem>> {
        return repository.getCommunityItemsByCategory(category)
    }
}

