package com.example.notestaking.repository

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.notestaking.data_access_object.NoteDao
import com.example.notestaking.database.NoteRoomDatabase
import com.example.notestaking.model.Note
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

//responsible for interacting with the database
class NoteRepository(application: Application) {
    val searchResults = MutableLiveData<List<Note>>()

    private var noteDao: NoteDao?
    val allNotes: LiveData<List<Note>>?
    init {
        val database: NoteRoomDatabase? = NoteRoomDatabase.getDatabase(application)
        noteDao = database?.noteDataAccessObject()
        allNotes = noteDao?.getAllNotes()
    }

    private val coroutineScope = CoroutineScope((Dispatchers.Main))

    fun createNote(newNote: Note) {
        coroutineScope.launch(Dispatchers.IO) {
            asynchronousInsert(newNote)
        }
    }


    private fun asynchronousInsert(note: Note) {
        noteDao?.createNote(note)
//        val noteResult = noteDao?.createNote(note)
//        print(noteResult)
    }

    fun deleteNote(noteId: Int) {
        coroutineScope.launch(Dispatchers.IO) {
            asynchronousDelete(noteId)
        }
    }

    private fun asynchronousDelete(noteId: Int) {
        noteDao?.deleteNote(noteId)
    }

    fun findNote(noteTitle: String) {
        coroutineScope.launch(Dispatchers.IO) {
            searchResults.value = asynchronousFind(noteTitle)
        }
    }

    private suspend fun  asynchronousFind(noteTitle: String): List<Note>? = coroutineScope.async(Dispatchers.IO) {
        return@async noteDao?.findNote(noteTitle)
    }.await()

    fun updateNote(updatedNote: Note) {
        coroutineScope.launch(Dispatchers.IO) {
            asynchronousUpdate(updatedNote)
        }
    }

    private fun asynchronousUpdate(updatedNote: Note) {
        noteDao?.updateNote(updatedNote)
    }

}