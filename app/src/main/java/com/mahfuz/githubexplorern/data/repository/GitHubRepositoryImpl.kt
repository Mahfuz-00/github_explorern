package com.mahfuz.githubexplorern.data.repository

import com.mahfuz.githubexplorern.data.remote.ApiService
import com.mahfuz.githubexplorern.domain.model.Repo
import com.mahfuz.githubexplorern.domain.model.User
import com.mahfuz.githubexplorern.util.toDomain
import javax.inject.Inject

/**
 * Real implementation - Calls API
 * Like class GitHubRepoImpl extends GitHubRepo
 */
class GitHubRepositoryImpl @Inject constructor(
    private val api: ApiService
) : GitHubRepository {

    override suspend fun getUser(username: String): Result<User> = try {
        val dto = api.getUser(username)
        Result.success(dto.toDomain())
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun getRepos(username: String): Result<List<Repo>> = try {
        val dtos = api.getRepos(username)
        Result.success(dtos.map { it.toDomain() })
    } catch (e: Exception) {
        Result.failure(e)
    }
}