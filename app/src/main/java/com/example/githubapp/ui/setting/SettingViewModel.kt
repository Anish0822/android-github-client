package com.example.githubapp.ui.setting

import com.example.githubapp.base.BaseViewModel
import com.example.githubapp.repository.GitHubRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SettingViewModel @Inject constructor(private val repository: GitHubRepository) :
    BaseViewModel<SettingNavigator>() {

    fun onBackClicked() {
        navigator?.onBackClicked()
    }

    fun signOutClicked() {
        navigator?.onSignOutClicked()
    }
}