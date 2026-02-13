package com.ary.capacitycontrol.ui.menu

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.FormatListNumbered
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ary.capacitycontrol.R
import com.ary.capacitycontrol.ui.Destinations
import com.ary.capacitycontrol.ui.log.LogScreen
import com.ary.capacitycontrol.ui.map.MapScreen
import com.ary.capacitycontrol.ui.metrics.MetricsScreen
import com.ary.capacitycontrol.ui.theme.CapacityControlTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    rootNavController: NavHostController
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val items = listOf(
        BottomNavItem.Map,
        BottomNavItem.Metrics,
        BottomNavItem.Log
    )

    MenuUI(
        tabItems = items,
        navController = navController,
        currentRoute = currentRoute,
        navigation = {
            TabsNavigation(
                navController
            )
        }
    )
}

@Composable
fun MenuUI(
    tabItems: List<BottomNavItem> = listOf(),
    navController: NavHostController,
    currentRoute: String? = null,
    navigation: @Composable () -> Unit,
) {
    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                navController,
                tabItems,
                currentRoute
            )
        },
    )
    { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            navigation()
        }
    }
}

@Composable
fun BottomNavigationBar(
    navController: NavController,
    items: List<BottomNavItem>,
    currentRoute: String?
) {
    BottomAppBar {
        NavigationBar(
            contentColor = Color.Black
        ) {
            items.forEach { item ->
                NavigationBarItem(
                    icon = {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = stringResource(item.titleResourceId)
                        )
                    },
                    label = {
                        Text(
                            text = stringResource(item.titleResourceId),
                            fontSize = 9.sp
                        )
                    },
                    alwaysShowLabel = true,
                    selected = currentRoute == item.screenRoute,
                    onClick = {
                        navController.navigate(item.screenRoute) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun TabsNavigation(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Destinations.MAP_ROUTE,
    ) {
        composable(Destinations.MAP_ROUTE) {
            MapScreen()
        }
        composable(Destinations.METRICS_ROUTE) {
            MetricsScreen()
        }
        composable(Destinations.LOG_ROUTE) {
            LogScreen()
        }
    }
}

sealed class BottomNavItem(
    var titleResourceId: Int,
    var icon: ImageVector,
    var screenRoute: String
) {
    data object Map : BottomNavItem(
        R.string.map,
        Icons.Default.LocationOn,
        Destinations.MAP_ROUTE
    )

    data object Metrics :
        BottomNavItem(
            R.string.metrics,
            Icons.Default.BarChart,
            Destinations.METRICS_ROUTE
        )

    data object Log :
        BottomNavItem(
            R.string.log,
            Icons.Default.FormatListNumbered,
            Destinations.LOG_ROUTE
        )
}

@Preview(showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES, apiLevel = 34)
@Preview(showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_NO, apiLevel = 34)
@Composable
fun MenuScreenPreview() {
    CapacityControlTheme {
        MenuUI(
            tabItems = listOf(BottomNavItem.Map, BottomNavItem.Metrics, BottomNavItem.Log),
            navController = rememberNavController(),
            currentRoute = Destinations.MAP_ROUTE,
            navigation = {}
        )
    }
}