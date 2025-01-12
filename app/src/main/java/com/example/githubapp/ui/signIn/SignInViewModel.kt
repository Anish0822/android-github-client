package com.example.githubapp.ui.signIn

import com.example.githubapp.base.BaseViewModel
import com.example.githubapp.repository.GitHubRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(private val repository: GitHubRepository) :
    BaseViewModel<SignInNavigator>() {

        fun onSingInClicked(){
            navigator?.onSingInClicked()
        }
}