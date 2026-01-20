package com.google.firebase.codelab.noteapp

import androidx.compose.foundation.layout.padding
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun NotesListScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "My Notes") },
                actions = {
                    IconButton(onClick = {
                        navController.navigate(Screen.SignInScreen.route) {
                            popUpTo(Screen.SignInScreen.route) {
                                inclusive = true
                            }
                        }
                    }) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Logout")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(Screen.NoteEditorScreen.route) }) {
                Icon(Icons.Default.Add, contentDescription = "New Note")
            }
        }
    ) {
        // TODO: Display list of notes
    }
}

@Preview(showBackground = true)
@Composable
fun NotesListScreenPreview() {
    NotesListScreen(rememberNavController())
}