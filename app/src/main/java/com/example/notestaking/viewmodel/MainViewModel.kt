package com.example.notestaking.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.notestaking.model.Note
import com.example.notestaking.repository.NoteRepository

class MainViewModel(application: Application): AndroidViewModel(application) {
    private val repository = NoteRepository(application)
    private val allNotes: LiveData<List<Note>>? = repository.allNotes
//    private val searchResults: MutableLiveData<List<Note>> = repository.searchResults

    fun createNote(note: Note) {
        repository.createNote(note)
    }

    fun findNote(noteTitle: String) {
        repository.findNote(noteTitle)
    }

    fun deleteNote(noteId: Int) {
        repository.deleteNote(noteId)
    }

//    fun getSearchResults(): MutableLiveData<List<Note>> {
//        return searchResults
//    }

    fun getAllNotes(): LiveData<List<Note>>? {
        return allNotes
    }

    fun updateNote(note: Note) {
        repository.updateNote(note)
    }
}