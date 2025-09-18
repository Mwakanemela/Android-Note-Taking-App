package com.example.notestaking.create_new_note_activity

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import com.example.notestaking.MainActivity
import com.example.notestaking.R
import com.example.notestaking.databinding.ActivityCreateNewNoteBinding
import com.example.notestaking.model.Note
import com.example.notestaking.viewmodel.MainViewModel
import com.google.android.material.snackbar.Snackbar
import java.util.Date

class CreateNewNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCreateNewNoteBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCreateNewNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.backImageView.setOnClickListener {
            finish()
        }

        saveNoteButtonListenerSetup()

    }

    private fun saveNoteButtonListenerSetup() {
        binding.saveNewNoteButton.setOnClickListener {
            val noteTitle = binding.notesTitleEditText.text.toString().trim()
            val noteDescription = binding.noteDescriptionEditText.text.toString().trim()
            val createdTime = System.currentTimeMillis()

            if (noteTitle.isNotEmpty() && noteDescription.isNotEmpty()) {
                val note = Note(
                    noteTitle = noteTitle,
                    noteDescription = noteDescription,
                    createdTime = createdTime
                )
                viewModel.createNote(note)
                clearInputFields()
                Snackbar.make(binding.root, "Note Saved Successfully", Snackbar.LENGTH_LONG).show()
                finish()
            }else {
                Snackbar.make(binding.root, "All Inputs are required...", Snackbar.LENGTH_LONG).show()
            }
        }
    }
    private fun clearInputFields() {
        binding.notesTitleEditText.setText("")
        binding.noteDescriptionEditText.setText("")
    }
}