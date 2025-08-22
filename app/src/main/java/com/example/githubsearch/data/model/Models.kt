package com.example.githubsearch.data.model

import com.squareup.moshi.Json


// Top-level search response
data class SearchResponse(
    @Json(name = "total_count") val totalCount: Int,
    @Json(name = "incomplete_results") val incomplete: Boolean,
    val items: List<Repo>
)


// Minimal repo fields we display
data class Repo(
    val id: Long,
    @Json(name = "full_name") val fullName: String,
    val description: String?,
    @Json(name = "stargazers_count") val stars: Int,
    val language: String?,
    @Json(name = "html_url") val htmlUrl: String
)