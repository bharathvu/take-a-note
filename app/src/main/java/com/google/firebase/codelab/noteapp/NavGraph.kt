package com.google.firebase.codelab.noteapp

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class Screen(val route: String) {
    object SignInScreen : Screen("signin")
    object NotesListScreen : Screen("noteslist")
    object NoteEditorScreen : Screen("noteeditor")
}

@Composable
fun NavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Screen.SignInScreen.route) {
        composable(Screen.SignInScreen.route) {
            SignInScreen(navController = navController)
        }
        composable(Screen.NotesListScreen.route) {
            NotesListScreen(navController = navController)
        }
        composable(Screen.NoteEditorScreen.route) {
            NoteEditorScreen(navController = navController)
        }
    }
}