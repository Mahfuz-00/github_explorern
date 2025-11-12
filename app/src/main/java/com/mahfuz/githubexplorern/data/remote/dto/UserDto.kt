package com.mahfuz.githubexplorern.data.remote.dto

/**
 * DTO = Data Transfer Object
 * Raw JSON from API → Kotlin object
 * Like JsonSerializable in Flutter
 */
data class UserDto(
    val login: String,
    val name: String?,
    val avatar_url: String,
    val public_repos: Int,
    val followers: Int,
    val following: Int
)