package com.example.githubapp.repository

import com.example.githubapp.api.ApiService
import com.example.githubapp.api.response.GitHubUserListResponseItem
import com.example.githubapp.room.GitHubDao
import com.example.githubapp.room.GitHubRepoEntity
import javax.inject.Inject

class GitHubRepository @Inject constructor(
    private val apiService: ApiService,
    private val gitHubDao: GitHubDao
) {
    suspend fun getUserRepositories(): Result<List<GitHubUserListResponseItem>> {
        return try {
            val response = apiService.getGitHubUserRepos().body() ?: emptyList()
            val entities = response.map {
                GitHubRepoEntity(
                    id = it.id ?: 0,
                    name = it.name ?: "Unknown",
                    description = it.description,
                    stargazersCount = it.stargazersCount ?: 0,
                    language = it.language,
                    ownerName = it.owner?.login ?: "Unknown"
                )
            }
            gitHubDao.insertRepos(entities)
            Result.success(response)
        } catch (e: Exception) {
            val cachedRepos = gitHubDao.getAllRepos()
            if (cachedRepos.isNotEmpty()) {
                val fallbackResponse = cachedRepos.map {
                    GitHubUserListResponseItem(
                        id = it.id,
                        name = it.name,
                        description = it.description,
                        stargazersCount = it.stargazersCount,
                        language = it.language,
                        owner = null
                    )
                }
                Result.success(fallbackResponse)
            } else {
                Result.failure(e)
            }
        }
    }

    suspend fun searchRepositories(query: String): Result<List<GitHubUserListResponseItem>> {
        return try {
            val response = apiService.searchRepositories(query)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.items) // Extract items from wrapper
            } else {
                Result.failure(Exception("Failed to fetch search results"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
