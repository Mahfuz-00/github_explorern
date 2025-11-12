package com.mahfuz.githubexplorern.util

import com.mahfuz.githubexplorern.data.remote.dto.RepoDto
import com.mahfuz.githubexplorern.data.remote.dto.UserDto
import com.mahfuz.githubexplorern.domain.model.Repo
import com.mahfuz.githubexplorern.domain.model.User

/**
 * Extension functions to convert DTO → Domain
 * Like .toDomain() in Flutter
 */
fun UserDto.toDomain() = User(
    username = login,
    name = name,
    avatarUrl = avatar_url,
    reposCount = public_repos,
    followers = followers,
    following = following
)

fun RepoDto.toDomain() = Repo(
    id = id,
    name = name,
    description = description,
    stargazersCount = stargazers_count,
    forksCount = forks_count,
    language = language,
    htmlUrl = html_url,
    createdAt = created_at,
    fullName = name,
    watchersCount = watchers_count,
    openIssuesCount = open_issues_count,
    size = size,
    isPrivate = private,
    isFork = fork,
    updatedAt = updated_at,
    pushedAt = pushed_at,
    ownerLogin = owner["login"] as String,
    ownerAvatar = owner["avatar_url"] as String
)