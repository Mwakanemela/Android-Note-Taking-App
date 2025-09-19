package com.example.notestaking.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.notestaking.R
import com.example.notestaking.model.Note
import java.text.DateFormat


class NoteListAdapter(private val noteItemLayout: Int, private val onNoteItemClick: (Note) -> Unit): RecyclerView.Adapter<NoteListAdapter.ViewHolder>() {

    private var notesList: List<Note>? = null

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        var noteTitleTextView: TextView = itemView.findViewById(R.id.noteTitleTextView)
        var noteDescriptionTextView: TextView = itemView.findViewById(R.id.noteDescriptionTextView)
        var dateTextView: TextView = itemView.findViewById(R.id.dateTextView)
        var noteItemContainerConstraintLayout: ConstraintLayout = itemView.findViewById(R.id.noteItemContainerConstraintLayout)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteListAdapter.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(noteItemLayout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        notesList.let {note ->
            holder.noteTitleTextView.text = note!![position].noteTitle
            holder.noteDescriptionTextView.text = note[position].noteDescription
            val formattedTime = DateFormat.getTimeInstance().format(note[position].createdTime)
            holder.dateTextView.text = formattedTime
            holder.noteItemContainerConstraintLayout.setOnClickListener {
                onNoteItemClick(note[position])
            }
        }
    }

    override fun getItemCount(): Int {
        return if (notesList == null ) 0 else notesList!!.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setNotesList(notes: List<Note>) {
        notesList = notes
        notifyDataSetChanged()
//        notifyItemRangeChanged(0, notesList!!.size)
    }

    fun currentNotesList(): List<Note>? {
        return notesList
    }


}