package com.ary.capacitycontrol.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import com.ary.capacitycontrol.ui.menu.MenuScreen

/**
 * Graphs used in [Destinations]
 */
object Graphs {
    const val MAIN_APP = "main_graph"
}

/**
 * Screens used in [Destinations]
 */
private object Screens {
    const val MENU_SCREEN = "menu"
    const val MAP_SCREEN = "map"
    const val METRICS_SCREEN = "metrics"
    const val LOG_SCREEN = "log"
}

/**
 * Destinations used in the [MainActivity]
 */
object Destinations {
    const val MENU_ROUTE = Screens.MENU_SCREEN
    const val MAP_ROUTE = Screens.MAP_SCREEN
    const val METRICS_ROUTE = Screens.METRICS_SCREEN
    const val LOG_ROUTE = Screens.LOG_SCREEN
}


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Graphs.MAIN_APP
    ) {

        navigation(startDestination = Destinations.MENU_ROUTE, route = Graphs.MAIN_APP) {
            composable(Destinations.MENU_ROUTE) {
                MenuScreen(navController)
            }
        }
    }
}
