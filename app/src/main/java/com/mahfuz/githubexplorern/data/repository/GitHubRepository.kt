package com.mahfuz.githubexplorern.data.repository

import com.mahfuz.githubexplorern.domain.model.Repo
import com.mahfuz.githubexplorern.domain.model.User

/**
 * Repository Interface - Contract
 * Like abstract class GitHubRepo in Flutter
 */
interface GitHubRepository {
    suspend fun getUser(username: String): Result<User>
    suspend fun getRepos(username: String): Result<List<Repo>>
}