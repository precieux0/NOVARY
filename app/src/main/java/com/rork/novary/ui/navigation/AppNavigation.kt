package com.rork.novary.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rork.novary.ui.screens.*

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "onboarding"
    ) {
        composable("onboarding") {
            OnboardingScreen(navController = navController)
        }

        composable("login") {
            LoginScreen(navController = navController)
        }

        composable("register") {
            RegisterScreen(navController = navController)
        }

        composable("main") {
            HomeScreen(navController = navController)
        }

        composable("home") {
            HomeScreen(navController = navController)
        }

        composable("feed") {
            FeedScreen(navController = navController)
        }

        composable("jobs") {
            JobsScreen(navController = navController)
        }

        composable("messages") {
            MessagesScreen(navController = navController)
        }

        composable("profile") {
            ProfileScreen(navController = navController)
        }

        composable(
            "profile/{userId}",
            arguments = listOf(navArgument("userId") { type = NavType.StringType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId")
            ProfileScreen(navController = navController, userId = userId)
        }

        composable("settings") {
            SettingsScreen(navController = navController)
        }

        composable("search") {
            SearchScreen(navController = navController)
        }

        composable("notifications") {
            // NotificationsScreen(navController = navController)
            HomeScreen(navController = navController)
        }

        composable("legal_notice") {
            LegalNoticeScreen(navController = navController)
        }

        composable("privacy_policy") {
            PrivacyPolicyScreen(navController = navController)
        }

        composable("terms_of_service") {
            TermsOfServiceScreen(navController = navController)
        }

        composable("faq") {
            FAQScreen(navController = navController)
        }

        composable("create_post") {
            FeedScreen(navController = navController)
        }

        composable(
            "post_comments/{postId}",
            arguments = listOf(navArgument("postId") { type = NavType.StringType })
        ) {
            FeedScreen(navController = navController)
        }

        composable("create_job") {
            JobsScreen(navController = navController)
        }

        composable(
            "job_detail/{jobId}",
            arguments = listOf(navArgument("jobId") { type = NavType.StringType })
        ) {
            JobsScreen(navController = navController)
        }

        composable(
            "chat/{conversationId}",
            arguments = listOf(navArgument("conversationId") { type = NavType.StringType })
        ) {
            MessagesScreen(navController = navController)
        }

        composable("new_message") {
            MessagesScreen(navController = navController)
        }

        composable("edit_profile") {
            ProfileScreen(navController = navController)
        }
    }
}
