package com.example.notestaking.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "my_notes")
data class Note(

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "noteId")
    var id: Int = 0,

    @ColumnInfo(name = "noteTitle")
    var noteTitle: String,

    @ColumnInfo(name = "noteDescription")
    var noteDescription: String,

    var createdTime: Long
)