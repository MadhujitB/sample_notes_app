package com.example.notesapp.data.repository

import com.example.notesapp.data.local.dao.NoteDao
import com.example.notesapp.data.local.entity.Note
import kotlinx.coroutines.flow.Flow

class NoteRepository(
    private val noteDao: NoteDao
) {

    fun getNotes(): Flow<List<Note>> {
        return noteDao.getNotes()
    }

    suspend fun insertNote(note: Note) {
        noteDao.insertNote(note)
    }

    suspend fun deleteNote(note: Note) {
        noteDao.deleteNote(note)
    }
}