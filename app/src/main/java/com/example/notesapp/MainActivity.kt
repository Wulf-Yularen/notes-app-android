package com.example.notesapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notesapp.data.AppDatabase
import com.example.notesapp.data.NoteEntity
import com.example.notesapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: AppDatabase
    private lateinit var adapter: NotesAdapter
    private val notes = mutableListOf<NoteEntity>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getInstance(this)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = NotesAdapter(
            notes = notes,
            onClick = { note ->
                val intent = Intent(this, EditNoteActivity::class.java)
                intent.putExtra("id", note.id)
                intent.putExtra("title", note.title)
                intent.putExtra("text", note.text)
                startActivity(intent)
            },
            onDelete = { note ->
                showDeleteDialog(note)
            }
        )

        binding.recyclerView.adapter = adapter

        binding.addNoteButton.setOnClickListener {
            startActivity(Intent(this, EditNoteActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadNotes()
    }

    private fun loadNotes() {
        notes.clear()
        notes.addAll(db.noteDao().getAll())
        adapter.notifyDataSetChanged()
    }

    private fun showDeleteDialog(note: NoteEntity) {
        AlertDialog.Builder(this)
            .setTitle("Удаление заметки")
            .setMessage("Удалить заметку \"${note.title}\"?")
            .setPositiveButton("Удалить") { _, _ ->
                db.noteDao().delete(note)
                loadNotes()
            }
            .setNegativeButton("Отмена", null)
            .show()
    }
}
