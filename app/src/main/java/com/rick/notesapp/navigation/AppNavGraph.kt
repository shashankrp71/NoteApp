package com.rick.notesapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rick.notesapp.presentation.home.HomeScreen


enum class Routes{
    HOME,
    NOTE_CREATION,
    NOTE_UPDATE
}

sealed class Screen(
    val route: String
){
    object Home: Screen(Routes.HOME.name)
    object NoteCreation: Screen(Routes.NOTE_CREATION.name)
    object NoteUpdate: Screen(Routes.NOTE_UPDATE.name)
}

@Composable
fun AppNavGraph(defaultScreen: String = Screen.Home.route) {

    NavHost(navController = rememberNavController(), startDestination = defaultScreen){
        composable(Screen.Home.route) {
            HomeScreen()
        }
    }

}