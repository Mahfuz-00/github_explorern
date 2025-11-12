package com.mahfuz.githubexplorern.data.remote.dto

import com.mahfuz.githubexplorern.domain.model.Repo

data class RepoDto(
    val id: Long,
    val name: String,
    val full_name: String,
    val description: String?,
    val stargazers_count: Int,
    val forks_count: Int,
    val watchers_count: Int,
    val open_issues_count: Int,
    val size: Int,
    val private: Boolean,
    val fork: Boolean,
    val language: String?,
    val html_url: String,
    val created_at: String,
    val updated_at: String?,
    val pushed_at: String?,
    val owner: Map<String, Any>
) {
    fun toRepo(): Repo {
        return Repo(
            id = id,
            name = name,
            fullName = full_name,
            description = description,
            stargazersCount = stargazers_count,
            forksCount = forks_count,
            watchersCount = watchers_count,
            openIssuesCount = open_issues_count,
            size = size,
            isPrivate = private,
            isFork = fork,
            language = language,
            htmlUrl = html_url,
            createdAt = created_at,
            updatedAt = updated_at,
            pushedAt = pushed_at,
            ownerLogin = owner["login"] as String,
            ownerAvatar = owner["avatar_url"] as String
        )
    }
}