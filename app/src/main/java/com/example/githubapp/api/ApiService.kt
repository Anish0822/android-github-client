package com.example.githubapp.api

import com.example.githubapp.api.response.GitHubUserListResponseItem
import com.example.githubapp.api.response.SearchWrapperResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("users/octocat/repos")
    suspend fun getGitHubUserRepos(): Response<List<GitHubUserListResponseItem>>

    @GET("search/repositories")
    suspend fun searchRepositories(
        @Query("q") query: String
    ): Response<SearchWrapperResponse<GitHubUserListResponseItem>>
}
