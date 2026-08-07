package com.example.notesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.notesapp.data.local.database.NotesDatabase
import com.example.notesapp.data.repository.NoteRepository
import com.example.notesapp.ui.screen.NotesScreen
import com.example.notesapp.ui.theme.NotesAppTheme
import com.example.notesapp.viewmodel.NotesViewModel
import com.example.notesapp.viewmodel.NotesViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // Create Database
        val database = NotesDatabase.getDatabase(applicationContext)

        // Get DAO
        val noteDao = database.noteDao()

        // Create Repository
        val repository = NoteRepository(noteDao)

        // Create ViewModel Factory
        val factory = NotesViewModelFactory(repository)

        // Create ViewModel
        val viewModel = ViewModelProvider(
            this,
            factory
        )[NotesViewModel::class.java]

        setContent {
            NotesAppTheme {
                NotesScreen(
                    viewModel = viewModel
                )
            }
        }
    }
}

