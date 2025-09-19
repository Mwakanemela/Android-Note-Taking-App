package com.example.notestaking.data_access_object

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.notestaking.model.Note

@Dao
interface NoteDao {
    @Insert
    fun createNote(note: Note)

    @Query("SELECT * FROM my_notes WHERE noteTitle = :noteTitle")
    fun findNote(noteTitle: String): List<Note>

    @Query("DELETE FROM my_notes WHERE noteId = :noteId")
    fun deleteNote(noteId: Int)

    @Query("SELECT * FROM my_notes")
    fun getAllNotes(): LiveData<List<Note>>

    @Update
    fun updateNote(note: Note)
}