package com.example.notestaking.ui_activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notestaking.R
import com.example.notestaking.adapters.NoteDetailsAdapter
import com.example.notestaking.databinding.ActivityNoteDetailsBinding
import com.example.notestaking.model.Note
import com.example.notestaking.viewmodel.MainViewModel
import com.google.android.material.snackbar.Snackbar

class NoteDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNoteDetailsBinding

    private lateinit var noteDetailsAdapter: NoteDetailsAdapter
    private val viewModel: MainViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityNoteDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.backImageView.setOnClickListener {
            finish()
        }


        val note = intent.getParcelableExtra<Note>("note") as Note


        setupAdapter(note)


//        binding.textView.text = note.noteTitle
    }

    private fun setupAdapter(note: Note) {
        noteDetailsAdapter = NoteDetailsAdapter(note) { updatedTask ->
            viewModel.updateNote(updatedTask)
            Snackbar.make(binding.root, "Note ${note.noteTitle} updated successfully!", Snackbar.LENGTH_LONG).show()
            finish() // or navigate back
        }

        binding.noteItemRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.noteItemRecyclerView.adapter = noteDetailsAdapter
    }
}
