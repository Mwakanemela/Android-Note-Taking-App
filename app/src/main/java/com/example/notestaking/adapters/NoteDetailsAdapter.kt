package com.example.notestaking.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.RecyclerView
import com.example.notestaking.R
import com.example.notestaking.model.Note

class NoteDetailsAdapter(
    var note: Note,
    private val updateNoteItemButtonClick: (Note) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VIEW_TYPE_HEADER = 0
        private const val VIEW_TYPE_CONTENT = 1
        private const val VIEW_TYPE_FOOTER = 2

    }
    override fun getItemViewType(position: Int): Int = when (position) {
//        0 -> VIEW_TYPE_HEADER
        0 -> VIEW_TYPE_CONTENT
        1 -> VIEW_TYPE_FOOTER
        else -> throw IllegalArgumentException("Invalid position")
    }

    override fun getItemCount(): Int = 2 // Header, Content, Footer

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        return when (viewType) {
//            VIEW_TYPE_HEADER -> {
//                val view = inflater.inflate(R.layout.item_header, parent, false)
//                HeaderViewHolder(view)
//            }
            VIEW_TYPE_CONTENT -> {
                val view = inflater.inflate(R.layout.note_item_layout, parent, false)
                ContentViewHolder(view)
            }
            VIEW_TYPE_FOOTER -> {
                val view = inflater.inflate(R.layout.note_item_footer_layout, parent, false)
                FooterViewHolder(view, updateNoteItemButtonClick)
            }
            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
//            is HeaderViewHolder -> holder.bind(note)
            is ContentViewHolder -> holder.bind(note)
            is FooterViewHolder -> holder.bind(note)
        }
    }

    // ViewHolders

//    class HeaderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
//        private val textHeader: TextView = view.findViewById(R.id.textHeader)
//
//        fun bind(task: Note) {
//            textHeader.text = "Task ID: ${task.id}"
//        }
//    }

    class ContentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val editTitle: EditText = view.findViewById(R.id.notesTitleEditText)
        private val editDescription: EditText = view.findViewById(R.id.noteDescriptionEditText)

        fun bind(note: Note) {
            editTitle.setText(note.noteTitle)
            editDescription.setText(note.noteDescription)

            // Listen for changes
            editTitle.addTextChangedListener {
                note.noteTitle = it.toString()
            }

            editDescription.addTextChangedListener {
                note.noteDescription = it.toString()
            }
        }
    }

    class FooterViewHolder(view: View, val updateNoteItemButtonClick: (Note) -> Unit) : RecyclerView.ViewHolder(view) {
        private val updateButton: Button = view.findViewById(R.id.updateNoteButton)

        fun bind(note: Note) {
            updateButton.setOnClickListener {
                // Save logic should be handled via callback or viewmodel
                updateNoteItemButtonClick(note)
            }
        }
    }
}
