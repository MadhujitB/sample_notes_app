package com.example.notesapp.viewmodel

import com.example.notesapp.data.local.entity.Note

data class NotesState(
    val notes: List<Note> = emptyList()
)