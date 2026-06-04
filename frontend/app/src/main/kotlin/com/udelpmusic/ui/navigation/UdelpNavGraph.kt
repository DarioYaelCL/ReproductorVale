package com.udelpmusic.ui.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.udelpmusic.ui.player.Miniplayer
import com.udelpmusic.ui.player.PlayerController
import com.udelpmusic.ui.screens.album.AlbumDetailScreen
import com.udelpmusic.ui.screens.artist.ArtistDetailScreen
import com.udelpmusic.ui.screens.auth.AuthScreen
import com.udelpmusic.ui.screens.home.HomeScreen
import com.udelpmusic.ui.screens.library.LibraryScreen
import com.udelpmusic.ui.screens.player.PlayerScreen
import com.udelpmusic.ui.screens.search.SearchScreen
import com.udelpmusic.ui.theme.PastelBackground
import com.udelpmusic.ui.theme.PastelPrimary
import com.udelpmusic.ui.theme.PastelSurface
import com.udelpmusic.ui.theme.PastelTextPrimary
import com.udelpmusic.ui.theme.PastelTextSecondary
import javax.inject.Inject

@Composable
fun UdelpNavGraph(playerController: PlayerController) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomBarScreens = listOf(Screen.Home.route, Screen.Search.route, Screen.Library.route)
    val showBottomBar = currentRoute in bottomBarScreens

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                Column {
                    // Miniplayer anclado sobre la navbar
                    Miniplayer(
                        playerController = playerController,
                        onExpandClick = {
                            val song = playerController.currentSong.value
                            if (song != null) {
                                navController.navigate(Screen.Player.createRoute(song.id))
                            }
                        }
                    )
                    NavigationBar(
                        containerColor = PastelSurface,
                        contentColor = PastelTextPrimary
                    ) {
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
                            label = { Text("Buscar") },
                            selected = currentRoute == Screen.Search.route,
                            onClick = {
                                navController.navigate(Screen.Search.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = PastelSurface,
                                selectedTextColor = PastelPrimary,
                                indicatorColor = PastelPrimary,
                                unselectedIconColor = PastelTextSecondary,
                                unselectedTextColor = PastelTextSecondary
                            )
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                            label = { Text("Inicio") },
                            selected = currentRoute == Screen.Home.route,
                            onClick = {
                                navController.navigate(Screen.Home.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = PastelSurface,
                                selectedTextColor = PastelPrimary,
                                indicatorColor = PastelPrimary,
                                unselectedIconColor = PastelTextSecondary,
                                unselectedTextColor = PastelTextSecondary
                            )
                        )
                        NavigationBarItem(
                            icon = { Icon(Icons.Default.LibraryMusic, contentDescription = "Biblioteca") },
                            label = { Text("Biblioteca") },
                            selected = currentRoute == Screen.Library.route,
                            onClick = {
                                navController.navigate(Screen.Library.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = PastelSurface,
                                selectedTextColor = PastelPrimary,
                                indicatorColor = PastelPrimary,
                                unselectedIconColor = PastelTextSecondary,
                                unselectedTextColor = PastelTextSecondary
                            )
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Auth.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.Auth.route) { AuthScreen(navController) }
            composable(Screen.Home.route) { HomeScreen(navController, playerController) }
            composable(Screen.Search.route) { SearchScreen(navController, playerController) }
            composable(Screen.Library.route) { LibraryScreen(navController) }
            composable(
                route = Screen.Player.route,
                arguments = listOf(navArgument("songId") { type = NavType.LongType })
            ) { backStackEntry ->
                val songId = backStackEntry.arguments?.getLong("songId") ?: 0L
                PlayerScreen(navController, songId)
            }
            composable(
                route = Screen.ArtistDetail.route,
                arguments = listOf(navArgument("artistId") { type = NavType.LongType })
            ) { backStackEntry ->
                val artistName = backStackEntry.arguments?.getString("artistName") ?: ""
                ArtistDetailScreen(artistName, navController)
            }
            composable(
                route = Screen.AlbumDetail.route,
                arguments = listOf(navArgument("albumId") { type = NavType.LongType })
            ) { backStackEntry ->
                val albumTitle = backStackEntry.arguments?.getString("albumTitle") ?: ""
                AlbumDetailScreen(albumTitle, navController)
            }
        }
    }
}
