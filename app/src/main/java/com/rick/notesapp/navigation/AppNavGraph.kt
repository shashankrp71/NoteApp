package com.rick.notesapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rick.notesapp.presentation.create_note.CreateNoteScreen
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
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = defaultScreen){
        composable(Screen.Home.route) {
            HomeScreen(
                onCreateNote = { nav.navigate(Screen.NoteCreation.route)}
            )
        }
        composable(Screen.NoteCreation.route) {
            CreateNoteScreen(
                onBackHome = {
                    nav.navigate(Screen.Home.route){
                        popUpTo(0){
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
    }

}