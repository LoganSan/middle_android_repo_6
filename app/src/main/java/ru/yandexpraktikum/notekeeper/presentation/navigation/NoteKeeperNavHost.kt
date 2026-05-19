package ru.yandexpraktikum.notekeeper.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ru.yandexpraktikum.add_note.presentation.AddNoteScreen
import ru.yandexpraktikum.add_note.presentation.AddNoteViewModel
import ru.yandexpraktikum.all_notes.presentation.AllNotesScreen
import ru.yandexpraktikum.all_notes.presentation.AllNotesViewModel
import ru.yandexpraktikum.notekeeper.di.AppComponent

@Composable
fun NoteKeeperNavHost(
    appComponent: AppComponent,
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.AllNotes.route
    ) {
        val componentProvider = appComponent.componentProvider()

        composable(route = Screen.AllNotes.route) {
            val allNotesComponent = componentProvider.initAllNotesComponent()
            val vm: AllNotesViewModel = viewModel(
                factory = allNotesComponent.allNotesViewModelFactory()
            )
            DisposableEffect(Unit) {
                onDispose {
                    componentProvider.clearAllNotesComponent()
                }
            }
            AllNotesScreen(
                viewModel = vm,
                onAddNoteClick = {
                    navController.navigate(Screen.AddNote.route)
                }
            )
        }
        composable(route = Screen.AddNote.route) {
            val addNoteComponent = componentProvider.initAddNoteComponent()
            val vm: AddNoteViewModel = viewModel(
                factory = addNoteComponent.addNoteViewModelFactory()
            )
            // Очистите компонент при выходе с экрана
            DisposableEffect(Unit) {
                onDispose {
                    componentProvider.clearAddNoteComponent()
                }
            }

            AddNoteScreen(
                viewModel = vm,
                onBackClick = {
                    componentProvider.clearAddNoteComponent()
                    navController.popBackStack()
                }
            )
        }
    }
}