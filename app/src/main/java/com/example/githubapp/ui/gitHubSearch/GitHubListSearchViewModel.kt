package com.example.githubapp.ui.gitHubSearch

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.githubapp.api.response.GitHubUserListResponseItem
import com.example.githubapp.base.BaseViewModel
import com.example.githubapp.repository.GitHubRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GitHubListSearchViewModel @Inject constructor(private val repository: GitHubRepository) :
    BaseViewModel<GitHubListSearchNavigator>() {

    private val _searchResults = MutableLiveData<List<GitHubUserListResponseItem>>()
    val searchResults: LiveData<List<GitHubUserListResponseItem>> = _searchResults

    fun searchRepositories(query: String) {
        viewModelScope.launch {
            navigator?.showProgressDialog()
            val result = repository.searchRepositories(query)
            navigator?.dismissProgressDialog()

            result.onSuccess { repositories ->
                _searchResults.postValue(repositories)
            }.onFailure { exception ->
                navigator?.showMessage(exception.message ?: "Error fetching search results")
            }
        }
    }

    fun onBackClicked() {
        navigator?.onBackClicked()
    }
}