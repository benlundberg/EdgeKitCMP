package com.app.edgekitcmp.features.showcase.notes.ui.nav

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.app.edgekitcmp.features.showcase.notes.detail.ui.NoteDetailScreen
import com.app.edgekitcmp.features.showcase.notes.ui.NotesScreen
import kotlinx.serialization.Serializable

@Serializable
object NotesRoute

@Serializable
data class NoteDetailRoute(val id: Int?)

fun NavGraphBuilder.notesNav(navHostController: NavHostController) {
    this.composable<NotesRoute> {
        NotesScreen(
            onBack = { navHostController.navigateUp() },
            onNoteClick = { id ->
                navHostController.navigate(NoteDetailRoute(id))
            }
        )
    }

    this.composable<NoteDetailRoute> {
        NoteDetailScreen(
            onBack = {
                navHostController.navigateUp()
            }
        )
    }
}