package com.example.notesapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.notesapp.data.AppDatabase
import com.example.notesapp.data.NoteEntity
import com.example.notesapp.databinding.ActivityEditNoteBinding

class EditNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditNoteBinding
    private lateinit var db: AppDatabase
    private var noteId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getInstance(this)

        noteId = intent.getIntExtra("id", -1).takeIf { it != -1 }

        binding.titleEdit.setText(intent.getStringExtra("title") ?: "")
        binding.textEdit.setText(intent.getStringExtra("text") ?: "")

        binding.saveButton.setOnClickListener {
            saveNote()
            finish()
        }
    }

    private fun saveNote() {
        val title = binding.titleEdit.text.toString()
        val text = binding.textEdit.text.toString()

        if (title.isBlank()) return

        val note = NoteEntity(
            id = noteId ?: 0,
            title = title,
            text = text
        )

        db.noteDao().insert(note)
    }
}
