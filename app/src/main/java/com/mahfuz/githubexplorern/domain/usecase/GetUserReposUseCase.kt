package com.mahfuz.githubexplorern.domain.usecase

import com.mahfuz.githubexplorern.data.repository.GitHubRepository
import com.mahfuz.githubexplorern.domain.model.Repo
import javax.inject.Inject

class GetUserReposUseCase @Inject constructor(
    private val repository: GitHubRepository
) {
    suspend operator fun invoke(username: String): Result<List<Repo>> =
        repository.getRepos(username)
}