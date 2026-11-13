package com.app.edgekitcmp.features.notes.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.notes.ui.NotesScreen
import com.app.edgekitcmp.features.notes.ui.model.UiNotesActions
import kotlinx.serialization.Serializable

@Serializable
object NotesRoute

fun NavGraphBuilder.notesNav(navHostController: NavHostController) {
    composable<NotesRoute> {
        NotesScreen(
            actions = UiNotesActions(
                onNoteClicked = {

                },
                onTextNoteClicked = {

                },
                onSearchClicked = {
                    
                }
            )
        ) {
            navHostController.navigateUp()
        }
    }
}