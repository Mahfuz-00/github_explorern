package com.mahfuz.githubexplorern

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class - Entry point for Hilt Dependency Injection.
 * Just like @HiltAndroidApp in Flutter with Get.put()
 *
 * Purpose:
 * - Enables Hilt across the entire app
 * - Must be declared in AndroidManifest.xml
 */
@HiltAndroidApp
class GitHubExplorerN : Application()