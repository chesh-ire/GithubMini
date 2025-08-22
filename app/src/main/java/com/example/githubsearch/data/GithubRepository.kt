package com.example.githubsearch.data


import com.example.githubsearch.data.model.Repo
import com.example.githubsearch.data.remote.NetworkModule



sealed interface Result<out T> {
    data class Success<T>(val data: T): Result<T>
    data class Error(val message: String): Result<Nothing>
    data object Loading: Result<Nothing>
}


class GithubRepository {
    private val api = NetworkModule.api


    suspend fun fetchTopRepos(query: String): Result<List<Repo>> = try {
// Optional: simulate tiny delay to show loading state in UI
// delay(400)
        val response = api.searchRepos(query = query)
        Result.Success(response.items)
    } catch (e: Exception) {
        Result.Error(e.message ?: "Unknown error")
    }
}