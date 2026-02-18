package com.example.reusear.ui.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.reusear.data.database.AppDatabase
import com.example.reusear.data.models.UpcyclingProject
import com.example.reusear.data.repository.ReUseARRepository
import kotlinx.coroutines.launch

class ProjectViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ReUseARRepository
    val allProjects: LiveData<List<UpcyclingProject>>
    val favoriteProjects: LiveData<List<UpcyclingProject>>
    val completedProjects: LiveData<List<UpcyclingProject>>

    init {
        val database = AppDatabase.getDatabase(application)
        repository = ReUseARRepository(
            database.projectDao(),
            database.communityItemDao(),
            database.badgeDao()
        )
        allProjects = repository.allProjects
        favoriteProjects = repository.favoriteProjects
        completedProjects = repository.completedProjects
    }

    fun insertProject(project: UpcyclingProject) = viewModelScope.launch {
        repository.insertProject(project)
    }

    fun updateProject(project: UpcyclingProject) = viewModelScope.launch {
        repository.updateProject(project)
    }

    fun deleteProject(project: UpcyclingProject) = viewModelScope.launch {
        repository.deleteProject(project)
    }

    fun toggleFavorite(projectId: Long, isFavorite: Boolean) = viewModelScope.launch {
        repository.toggleFavorite(projectId, isFavorite)
    }

    fun toggleCompleted(projectId: Long, isCompleted: Boolean) = viewModelScope.launch {
        repository.toggleCompleted(projectId, isCompleted)
        repository.checkAndUnlockBadges()
    }

    fun getProjectsByCategory(category: String): LiveData<List<UpcyclingProject>> {
        return repository.getProjectsByCategory(category)
    }
}

