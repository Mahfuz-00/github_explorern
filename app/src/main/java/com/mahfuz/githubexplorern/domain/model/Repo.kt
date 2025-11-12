package com.mahfuz.githubexplorern.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Repo(
    val id: Long,
    val name: String,
    val fullName: String,
    val description: String?,
    val stargazersCount: Int,
    val forksCount: Int,
    val watchersCount: Int,
    val openIssuesCount: Int,
    val size: Int,
    val isPrivate: Boolean,
    val isFork: Boolean,
    val language: String?,
    val htmlUrl: String,
    val createdAt: String,
    val updatedAt: String?,
    val pushedAt: String?,
    val ownerLogin: String,
    val ownerAvatar: String
) : Parcelable