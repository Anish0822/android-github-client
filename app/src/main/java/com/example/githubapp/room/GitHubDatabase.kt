package com.example.githubapp.room

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [GitHubRepoEntity::class], version = 1)
abstract class GitHubDatabase : RoomDatabase() {
    abstract fun gitHubDao(): GitHubDao
}
