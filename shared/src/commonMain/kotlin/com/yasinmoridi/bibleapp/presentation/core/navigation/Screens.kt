package com.yasinmoridi.bibleapp.presentation.core.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.yasinmoridi.bibleapp.presentation.feature.bible.BibleUI
import com.yasinmoridi.bibleapp.presentation.feature.home.HomeUI
import com.yasinmoridi.bibleapp.presentation.feature.journey.FaithJourneyUI
import com.yasinmoridi.bibleapp.presentation.feature.mood.MoodUI
import com.yasinmoridi.bibleapp.presentation.feature.plan.FindPlanUI
import com.yasinmoridi.bibleapp.presentation.feature.plan.PlanDetailUI
import com.yasinmoridi.bibleapp.presentation.feature.prayer.VersePrayerUI
import com.yasinmoridi.bibleapp.presentation.feature.quiz.QuizUI
import com.yasinmoridi.bibleapp.presentation.feature.splash.SplashUI

@Composable
fun SetUpNavGraph(navController: NavHostController) {
    fun navigateBottom(index: Int) {
        val destination = when (index) {
            0 -> AppDestination.Home
            1 -> AppDestination.Bible
            2 -> AppDestination.FindPlan
            3 -> AppDestination.FaithJourney
            else -> AppDestination.Home
        }
        navController.navigate(destination) {
            popUpTo(AppDestination.Home) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = AppDestination.Splash,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None }
    ) {
        composable<AppDestination.Splash> {
            SplashUI(navController = navController)
        }
        composable<AppDestination.Home> {
            HomeUI(
                onDetailClick = { book ->

                },
                onQuizClick = {
                    navController.navigate(AppDestination.Quiz)
                },
                onNavigate = {
                    navigateBottom(it)
                }
            )
        }

        composable<AppDestination.Quiz> {
            QuizUI(onBack = { navController.popBackStack() })
        }
        composable<AppDestination.Bible> {
            BibleUI(
                onBack = { navController.popBackStack() },
                onNavigate = { navigateBottom(it) }
            )
        }
        composable<AppDestination.FindPlan> {
            FindPlanUI(
                onPlanClick = { navController.navigate(AppDestination.PlanDetail) },
                onNavigate = { navigateBottom(it) }
            )
        }
        composable<AppDestination.PlanDetail> {
            PlanDetailUI(onBack = { navController.popBackStack() })
        }
        composable<AppDestination.VersePrayer> {
            VersePrayerUI(onBack = { navController.popBackStack() })
        }
        composable<AppDestination.Mood> {
            MoodUI(
                onBack = { navController.popBackStack() },
                onNavigate = { navigateBottom(it) }
            )
        }
        composable<AppDestination.FaithJourney> {
            FaithJourneyUI(onNavigate = { navigateBottom(it) })
        }
    }
}

