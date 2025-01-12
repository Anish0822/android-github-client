package com.example.githubapp.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface GitHubDao {

    @Query("SELECT * FROM github_repos")
    suspend fun getAllRepos(): List<GitHubRepoEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRepos(repos: List<GitHubRepoEntity>)
}
