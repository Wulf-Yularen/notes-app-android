package com.example.notesapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.data.NoteEntity
import com.example.notesapp.databinding.ItemNoteBinding

class NotesAdapter(
    private val notes: List<NoteEntity>,
    private val onClick: (NoteEntity) -> Unit,
    private val onDelete: (NoteEntity) -> Unit
) : RecyclerView.Adapter<NotesAdapter.NoteViewHolder>() {

    inner class NoteViewHolder(val binding: ItemNoteBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]

        holder.binding.noteTitle.text = note.title

        holder.itemView.setOnClickListener { onClick(note) }
        holder.binding.deleteButton.setOnClickListener { onDelete(note) }
    }

    override fun getItemCount() = notes.size
}
