package com.mahfuz.githubexplorern.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mahfuz.githubexplorern.domain.model.Repo
import com.mahfuz.githubexplorern.domain.model.User
import com.mahfuz.githubexplorern.domain.usecase.GetUserReposUseCase
import com.mahfuz.githubexplorern.domain.usecase.GetUserUseCase
import com.mahfuz.githubexplorern.presentation.ui.home.FilterCriteria
import com.mahfuz.githubexplorern.presentation.ui.home.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * HomeViewModel = BLoC
 * StateFlow = Stream<UiState>
 * Functions = Events (filter, toggle)
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase,
    private val getReposUseCase: GetUserReposUseCase,
    savedStateHandle: androidx.lifecycle.SavedStateHandle
) : ViewModel() {

    private val username: String = savedStateHandle.get<String>("username")!!

    // Like BehaviorSubject in BLoC
    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var originalRepos: List<Repo> = emptyList()

    init {
        loadData() // Like add(LoadEvent()) in BLoC
    }

    private fun loadData() = viewModelScope.launch {
        _uiState.value = HomeUiState.Loading

        getUserUseCase(username).onSuccess { user ->
            getReposUseCase(username).onSuccess { repos ->
                originalRepos = repos
                _uiState.value = HomeUiState.Success(user, repos, false)
            }.onFailure {
                _uiState.value = HomeUiState.Error(it.message ?: "Failed to load repos")
            }
        }.onFailure {
            _uiState.value = HomeUiState.Error(it.message ?: "User not found")
        }
    }

    fun filterRepos(criteria: FilterCriteria) {
        val current = (_uiState.value as? HomeUiState.Success) ?: return
        val filtered = when (criteria) {
            FilterCriteria.NAME_ASC -> current.repos.sortedBy { it.name }
            FilterCriteria.NAME_DESC -> current.repos.sortedByDescending { it.name }
            FilterCriteria.DATE_NEWEST -> current.repos.sortedByDescending { it.createdAt }
            FilterCriteria.DATE_OLDEST -> current.repos.sortedBy { it.createdAt }
            FilterCriteria.STARS -> current.repos.sortedByDescending { it.stargazersCount }
        }
        _uiState.value = current.copy(repos = filtered)
    }

    fun toggleView(isGrid: Boolean) {
        val current = (_uiState.value as? HomeUiState.Success) ?: return
        _uiState.value = current.copy(isGridView = isGrid)
    }
}