package com.example.githubapp.ui.gitHubList

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.githubapp.api.response.GitHubUserListResponseItem
import com.example.githubapp.base.BaseViewModel
import com.example.githubapp.repository.GitHubRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GitHubListViewModel @Inject constructor(private val repository: GitHubRepository) :
    BaseViewModel<GitHubListNavigator>() {

    fun onSearchClicked() {
        navigator?.onSearchClicked()
    }

    fun onSettingClicked() {
        navigator?.onSettingClicked()
    }

    private val _repositories = MutableLiveData<List<GitHubUserListResponseItem>?>()
    val repositories: MutableLiveData<List<GitHubUserListResponseItem>?> get() = _repositories

    private var originalRepositories: List<GitHubUserListResponseItem>? = null

    fun fetchRepositories() {
        navigator?.showProgressDialog()
        viewModelScope.launch {
            val result = repository.getUserRepositories()
            navigator?.dismissProgressDialog()
            result.onSuccess { repositories ->
                originalRepositories = repositories
                _repositories.postValue(repositories)
            }.onFailure { exception ->
                navigator?.showMessage(exception.message ?: "An unknown error occurred")
            }
        }
    }
}