package com.udelpmusic.ui.navigation

sealed class Screen(val route: String) {
    object Auth : Screen("auth")
    object Home : Screen("home")
    object Search : Screen("search")
    object Library : Screen("library")
    object Player : Screen("player/{songId}") {
        fun createRoute(songId: Long) = "player/$songId"
    }
    object ArtistDetail : Screen("artistDetail/{artistId}/{artistName}")
    object AlbumDetail : Screen("albumDetail/{albumId}/{albumTitle}")
}
