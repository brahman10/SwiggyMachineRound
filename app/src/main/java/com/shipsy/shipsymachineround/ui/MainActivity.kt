package com.shipsy.shipsymachineround.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.shipsy.shipsymachineround.ui.moviedetails.MovieDetailsScreen
import com.shipsy.shipsymachineround.ui.movielist.MovieListScreen
import com.shipsy.shipsymachineround.ui.nav.MovieNavigation
import com.shipsy.shipsymachineround.ui.theme.ShipsyMachineRoundTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShipsyMachineRoundTheme {
                MovieApp()
            }
        }
    }
}

@Composable
fun MovieApp() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = MovieNavigation.MOVIE_LIST,
        modifier = androidx.compose.ui.Modifier.fillMaxSize()
    ) {
        composable(MovieNavigation.MOVIE_LIST) {
            MovieListScreen.MovieListScreen(
                onMovieClick = { imdbId ->
                    navController.navigate(MovieNavigation.movieDetailsRoute(imdbId))
                }
            )
        }
        
        composable(
            route = "${MovieNavigation.MOVIE_DETAILS}/{imdbId}",
            arguments = listOf(
                navArgument("imdbId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val imdbId = backStackEntry.arguments?.getString("imdbId") ?: ""
            MovieDetailsScreen(imdbId = imdbId, navController = navController)
        }
    }
}
