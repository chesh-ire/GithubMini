package com.example.githubsearch.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.githubsearch.data.Result
import com.example.githubsearch.data.model.Repo
import com.example.githubsearch.data.GithubRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


sealed interface UiState {
    data object Idle: UiState
    data object Loading: UiState
    data class Success(val data: List<Repo>): UiState
    data class Error(val message: String): UiState
}


class HomeViewModel : ViewModel() {
    private val repo = GithubRepository()


    private val _state = MutableStateFlow<UiState>(UiState.Idle)
    val state: StateFlow<UiState> = _state


    fun search(query: String) {
        if (query.isBlank()) return
        _state.value = UiState.Loading
        viewModelScope.launch {
            when (val result = repo.fetchTopRepos(query)) {
                is Result.Success -> _state.value = UiState.Success(result.data)
                is Result.Error -> _state.value = UiState.Error(result.message)
                is Result.Loading -> _state.value = UiState.Loading
            }
        }
    }
}