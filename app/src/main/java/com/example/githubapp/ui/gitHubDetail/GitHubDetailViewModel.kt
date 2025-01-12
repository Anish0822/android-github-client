package com.example.githubapp.ui.gitHubDetail

import com.example.githubapp.base.BaseViewModel
import com.example.githubapp.repository.GitHubRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class GitHubDetailViewModel @Inject constructor(private val repository: GitHubRepository) :
    BaseViewModel<GitHubDetailNavigator>() {

    fun onBackClicked() {
        navigator?.onBackClicked()
    }
}
