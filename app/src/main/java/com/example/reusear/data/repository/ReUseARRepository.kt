package com.example.reusear.data.repository

import androidx.lifecycle.LiveData
import com.example.reusear.data.database.BadgeDao
import com.example.reusear.data.database.CommunityItemDao
import com.example.reusear.data.database.ProjectDao
import com.example.reusear.data.models.Badge
import com.example.reusear.data.models.CommunityItem
import com.example.reusear.data.models.UpcyclingProject

class ReUseARRepository(
    private val projectDao: ProjectDao,
    private val communityItemDao: CommunityItemDao,
    private val badgeDao: BadgeDao
) {

    // Projects
    val allProjects: LiveData<List<UpcyclingProject>> = projectDao.getAllProjects()
    val favoriteProjects: LiveData<List<UpcyclingProject>> = projectDao.getFavoriteProjects()
    val completedProjects: LiveData<List<UpcyclingProject>> = projectDao.getCompletedProjects()

    suspend fun insertProject(project: UpcyclingProject) = projectDao.insertProject(project)
    suspend fun updateProject(project: UpcyclingProject) = projectDao.updateProject(project)
    suspend fun deleteProject(project: UpcyclingProject) = projectDao.deleteProject(project)
    suspend fun getProjectById(id: Long) = projectDao.getProjectById(id)
    suspend fun toggleFavorite(projectId: Long, isFavorite: Boolean) =
        projectDao.updateFavoriteStatus(projectId, isFavorite)
    suspend fun toggleCompleted(projectId: Long, isCompleted: Boolean) =
        projectDao.updateCompletedStatus(projectId, isCompleted)
    suspend fun getCompletedProjectsCount() = projectDao.getCompletedCount()

    fun getProjectsByCategory(category: String): LiveData<List<UpcyclingProject>> =
        projectDao.getProjectsByCategory(category)

    // Community Items
    val allCommunityItems: LiveData<List<CommunityItem>> = communityItemDao.getAllItems()
    val offeredItems: LiveData<List<CommunityItem>> = communityItemDao.getOfferedItems()
    val requestedItems: LiveData<List<CommunityItem>> = communityItemDao.getRequestedItems()

    suspend fun insertCommunityItem(item: CommunityItem) = communityItemDao.insertItem(item)
    suspend fun updateCommunityItem(item: CommunityItem) = communityItemDao.updateItem(item)
    suspend fun deleteCommunityItem(item: CommunityItem) = communityItemDao.deleteItem(item)
    suspend fun getCommunityItemById(id: Long) = communityItemDao.getItemById(id)
    suspend fun getOfferedItemsCount() = communityItemDao.getOfferedCount()

    fun getCommunityItemsByCategory(category: String): LiveData<List<CommunityItem>> =
        communityItemDao.getItemsByCategory(category)

    // Badges
    val allBadges: LiveData<List<Badge>> = badgeDao.getAllBadges()
    val unlockedBadges: LiveData<List<Badge>> = badgeDao.getUnlockedBadges()

    suspend fun insertBadge(badge: Badge) = badgeDao.insertBadge(badge)
    suspend fun updateBadge(badge: Badge) = badgeDao.updateBadge(badge)
    suspend fun unlockBadge(badgeId: Long) = badgeDao.unlockBadge(badgeId, System.currentTimeMillis())
    suspend fun updateBadgeProgress(badgeId: Long, progress: Int) =
        badgeDao.updateBadgeProgress(badgeId, progress)
    suspend fun getUnlockedBadgesCount() = badgeDao.getUnlockedCount()

    // Check and unlock badges based on progress
    suspend fun checkAndUnlockBadges() {
        val completedCount = getCompletedProjectsCount()
        val offeredCount = getOfferedItemsCount()

        val badges = allBadges.value ?: return

        badges.forEach { badge ->
            if (!badge.isUnlocked) {
                val shouldUnlock = when (badge.name) {
                    "Primer Paso" -> completedCount >= 1
                    "Creador Novato" -> completedCount >= 3
                    "Artesano" -> completedCount >= 5
                    "Maestro del Reciclaje" -> completedCount >= 10
                    "Compartidor" -> offeredCount >= 5
                    else -> false
                }

                if (shouldUnlock) {
                    unlockBadge(badge.id)
                }
            }
        }
    }
}

