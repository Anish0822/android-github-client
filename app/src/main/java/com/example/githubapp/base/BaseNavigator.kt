package com.example.githubapp.base

interface BaseNavigator {
    fun showProgressDialog()
    fun dismissProgressDialog()
    fun showMessage(error: String?)
}