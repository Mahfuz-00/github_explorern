package com.mahfuz.githubexplorern.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Clean Domain Model - No dependency on API
 * Like freezed class in Flutter
 */
@Parcelize
data class User(
    val username: String,
    val name: String?,
    val avatarUrl: String,
    val reposCount: Int,
    val followers: Int,
    val following: Int
) : Parcelable