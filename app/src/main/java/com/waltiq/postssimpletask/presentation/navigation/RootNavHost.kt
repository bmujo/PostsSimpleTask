package com.waltiq.postssimpletask.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.waltiq.postssimpletask.presentation.screens.HomeScreen

@Composable
fun RootNavHost(nav: NavHostController) {

    val startDest = Routes.HOME

    NavHost(
        navController = nav,
        startDestination = startDest,
        route = Routes.START,
    ) {
        mainGraph(nav)
    }
}

private fun NavHostController.navigateAndClear(target: String, popUpRoute: String) {
    navigate(target) {
        popUpTo(popUpRoute) { inclusive = true }
        launchSingleTop = true
    }
}

/** MAIN GRAPH with BottomBar **/
private fun NavGraphBuilder.mainGraph(nav: NavHostController) {
    composable(Routes.HOME) {
        HomeScreen()
    }
}
