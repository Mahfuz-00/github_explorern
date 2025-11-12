package com.mahfuz.githubexplorern.domain.usecase

import com.mahfuz.githubexplorern.data.repository.GitHubRepository
import com.mahfuz.githubexplorern.domain.model.User
import javax.inject.Inject

/**
 * UseCase = Single responsibility
 * Like a function in BLoC: getUser(username)
 */
class GetUserUseCase @Inject constructor(
    private val repository: GitHubRepository
) {
    suspend operator fun invoke(username: String): Result<User> =
        repository.getUser(username)
}