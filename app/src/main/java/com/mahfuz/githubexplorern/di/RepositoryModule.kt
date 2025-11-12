package com.mahfuz.githubexplorern.di

import com.mahfuz.githubexplorern.data.repository.GitHubRepository
import com.mahfuz.githubexplorern.data.repository.GitHubRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Binds interface to implementation (like Get.put<Repo>(RepoImpl()))
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindGitHubRepository(
        impl: GitHubRepositoryImpl
    ): GitHubRepository
}