package com.example.notestaking.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.notestaking.data_access_object.NoteDao
import com.example.notestaking.model.Note

@Database(entities = [(Note::class)], exportSchema = false, version = 1)
abstract class NoteRoomDatabase: RoomDatabase() {

    abstract fun noteDataAccessObject(): NoteDao

    companion object {
        private var INSTANCE: NoteRoomDatabase? = null

        internal fun getDatabase(context: Context): NoteRoomDatabase? {
            if (INSTANCE == null) {
                synchronized(NoteRoomDatabase::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(
                            context.applicationContext,
                            NoteRoomDatabase::class.java,
                            "my_notes_database"
                        ).build()
                    }
                }

            }
            return INSTANCE
        }
    }
}