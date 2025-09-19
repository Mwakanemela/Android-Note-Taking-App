package com.example.notestaking.ui_activities

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.notestaking.R
import com.example.notestaking.databinding.ActivityNoteDetailsBinding
import com.example.notestaking.model.Note

class NoteDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNoteDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityNoteDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val note = intent.getParcelableExtra<Note>("note") as Note

        binding.textView.text = note.noteTitle
    }
}