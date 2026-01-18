package com.lenayoo.rumidays.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.lenayoo.rumidays.ui.screens.LaunchScreen
import com.lenayoo.rumidays.ui.screens.TransitionScreen
import com.lenayoo.rumidays.ui.screens.TodayQuoteScreen
import com.lenayoo.rumidays.ui.screens.PaywallScreen
import com.lenayoo.rumidays.ui.screens.SavedListScreen
import com.lenayoo.rumidays.ui.screens.SavedDetailScreen

object Routes {
    const val LAUNCH = "launch"
    const val TRANSITION = "transition"
    const val TODAY = "today"
    const val PAYWALL = "paywall"
    const val SAVED_LIST = "saved_list"
    const val SAVED_DETAIL = "saved_detail/{id}"
    fun savedDetail(id: String) = "saved_detail/$id"
}

@Composable
fun AppNav() {
    val nav = rememberNavController()

    NavHost(
        navController = nav,
        startDestination = Routes.LAUNCH
    ) {
        composable(Routes.LAUNCH) {
            LaunchScreen(
                onNext = { nav.navigate(Routes.TRANSITION) }
            )
        }

        composable(Routes.TRANSITION) {
            TransitionScreen(
                onNext = { nav.navigate(Routes.TODAY) }
            )
        }

        composable(Routes.TODAY) {
            TodayQuoteScreen(
                onGoSaved = { nav.navigate(Routes.SAVED_LIST) },
                onGoPaywall = { nav.navigate(Routes.PAYWALL) }
            )
        }

        composable(Routes.PAYWALL) {
            PaywallScreen(
                onClose = { nav.popBackStack() },
                onPurchased = {
                    // 구매 완료되면 Today로 돌아가서 저장 가능하도록
                    nav.popBackStack()
                }
            )
        }

        composable(Routes.SAVED_LIST) {
            SavedListScreen(
                onBack = { nav.popBackStack() },
                onOpenDetail = { id -> nav.navigate(Routes.savedDetail(id)) }
            )
        }

        composable(
            route = Routes.SAVED_DETAIL,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { entry ->
            val id = entry.arguments?.getString("id").orEmpty()
            SavedDetailScreen(
                quoteId = id,
                onBack = { nav.popBackStack() }
            )
        }
    }
}
