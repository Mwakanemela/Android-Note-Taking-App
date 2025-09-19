package com.example.notestaking

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.notestaking.adapters.NoteListAdapter
import com.example.notestaking.ui_activities.CreateNewNoteActivity
import com.example.notestaking.databinding.ActivityMainBinding
import com.example.notestaking.ui_activities.NoteDetailsActivity
import com.example.notestaking.viewmodel.MainViewModel
import com.google.android.material.snackbar.Snackbar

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
        listenerSetup()
        observeSetup()
        recyclerSetup()
    }

    private fun listenerSetup() {
        // Swipe to delete
        val itemTouchHelper = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val currentNotesList = noteListAdapter.currentNotesList()
                val note = currentNotesList?.get(viewHolder.adapterPosition)
                viewModel.deleteNote(note!!.id)

                Snackbar.make(binding.noteItemsListRecyclerView, "Note ${note.noteTitle} deleted", Snackbar.LENGTH_LONG)
                    .setAction("UNDO") {
                        viewModel.createNote(note)
                    }
                    .show()
            }
        })

        itemTouchHelper.attachToRecyclerView(binding.noteItemsListRecyclerView)

    }
    private fun recyclerSetup() {
        noteListAdapter = NoteListAdapter(R.layout.note_list_item_layout, ) {
            val intent = Intent(this@MainActivity, NoteDetailsActivity::class.java)
            intent.putExtra("note", it)
            startActivity(intent)
        }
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