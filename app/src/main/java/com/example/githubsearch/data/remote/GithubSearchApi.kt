package com.example.githubsearch.data.remote


import com.example.githubsearch.data.model.SearchResponse
import retrofit2.http.GET
import retrofit2.http.Query


interface GithubSearchApi {
    @GET("search/repositories")
    suspend fun searchRepos(
        @Query("q") query: String,
        @Query("sort") sort: String = "stars",
        @Query("order") order: String = "desc",
        @Query("per_page") perPage: Int = 20
    ): SearchResponse
}