package com.example.notestaking

import android.content.Intent
import android.opengl.Visibility
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notestaking.adapter.NoteListAdapter
import com.example.notestaking.create_new_note_activity.CreateNewNoteActivity
import com.example.notestaking.databinding.ActivityMainBinding
import com.example.notestaking.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding
    private lateinit var noteListAdapter: NoteListAdapter
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.createNewNoteButton.setOnClickListener {
            val intent = Intent(this@MainActivity, CreateNewNoteActivity::class.java)
            startActivity(intent)
        }
//        listenerSetup()
        observeSetup()
        recyclerSetup()
    }

    private fun recyclerSetup() {
        noteListAdapter = NoteListAdapter(R.layout.note_list_item_layout)
        binding.noteItemsListRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.noteItemsListRecyclerView.adapter = noteListAdapter
    }

    private fun observeSetup() {
        viewModel.getAllNotes()?.observe(this) {
            notes ->
            if (notes.isNotEmpty()) {
                displayRecyclerView()
                notes?.let {
                    noteListAdapter.setNotesList(it)
                }
            }else {
                displayEmptyResults()
            }

        }

//        viewModel.getSearchResults().observe(this) {
//            notes ->
//            notes?.let{
//                if (it.isNotEmpty()) {
//                    displayRecyclerView()
//                    noteListAdapter.setNotesList(it)
//                }else {
//                    displayEmptyResults()
//                }
//            }
//        }
    }


    private fun displayRecyclerView() {
        binding.emptyResultsTextView.visibility = View.GONE
        binding.noteItemsListRecyclerView.visibility = View.VISIBLE
    }

    private fun displayEmptyResults() {
        binding.emptyResultsTextView.visibility = View.VISIBLE
        binding.noteItemsListRecyclerView.visibility = View.INVISIBLE
    }
}