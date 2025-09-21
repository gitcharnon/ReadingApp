package com.charnonproject.readingapp.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.charnonproject.readingapp.state.AppStateManager
import com.charnonproject.readingapp.ui.screen.CategoriesScreen
import com.charnonproject.readingapp.ui.screen.FeedScreen
import com.charnonproject.readingapp.ui.screen.LibraryScreen
import com.charnonproject.readingapp.ui.screen.MeScreen
import com.charnonproject.readingapp.ui.screen.ReaderScreen

@Composable
fun AppNav(manager: AppStateManager) {
    val nav = rememberNavController()
    val items = listOf(Destination.Feed, Destination.Categories, Destination.Library, Destination.Me)

    Scaffold (
        bottomBar = {
            NavigationBar {
                val current by nav.currentBackStackEntryAsState()
                val route = current?.destination?.route
                items.forEach { destination ->
                    val selected = route?.startsWith(destination.route) == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            nav.navigate(destination.route) {
                                launchSingleTop = true
                                popUpTo(nav.graph.startDestinationId) { saveState = true}
                                restoreState = true
                            }
                        },
                        icon = { Icon(destination.icon(), null) },
                        label = { Text(destination.label)}
                    )
                }
            }
        }
    ) { pad ->
        NavHost(nav, startDestination = Destination.Feed.route, modifier = Modifier.padding(pad)) {
            composable(Destination.Feed.route ) { FeedScreen(nav) }
            composable(Destination.Categories.route) { CategoriesScreen(nav) }
            composable(Destination.Library.route) { LibraryScreen(nav) }
            composable(Destination.Me.route) { MeScreen(manager) }
            composable(
                Destination.Reader.route,
                arguments = listOf(navArgument("id"){ type = NavType.StringType })
            ) { ReaderScreen(nav) }
        }
    }
}