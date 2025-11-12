package com.mahfuz.githubexplorern.data.remote

import com.mahfuz.githubexplorern.data.remote.dto.RepoDto
import com.mahfuz.githubexplorern.data.remote.dto.UserDto
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Retrofit Interface = Dio HTTP Client
 * Defines API endpoints
 */
interface ApiService {
    @GET("users/{username}")
    suspend fun getUser(@Path("username") username: String): UserDto

    @GET("users/{username}/repos")
    suspend fun getRepos(@Path("username") username: String): List<RepoDto>
}