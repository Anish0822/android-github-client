package com.example.githubapp.room

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "github_repos")
@Parcelize
data class GitHubRepoEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val description: String?,
    val stargazersCount: Int,
    val language: String?,
    val ownerName: String
) : Parcelable

