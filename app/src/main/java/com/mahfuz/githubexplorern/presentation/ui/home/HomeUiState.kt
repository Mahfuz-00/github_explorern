package com.mahfuz.githubexplorern.presentation.ui.home

import com.mahfuz.githubexplorern.domain.model.Repo
import com.mahfuz.githubexplorern.domain.model.User

/**
 * UI State - Like BLoC State
 * Sealed class with Loading, Success, Error
 */
sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(
        val user: User,
        val repos: List<Repo>,
        val isGridView: Boolean = false
    ) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}