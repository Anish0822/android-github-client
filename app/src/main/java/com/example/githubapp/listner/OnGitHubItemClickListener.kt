package com.example.githubapp.listner

import com.example.githubapp.api.response.GitHubUserListResponseItem


interface OnGitHubItemClickListener {
    fun onItemClicked(repository: GitHubUserListResponseItem)
}
