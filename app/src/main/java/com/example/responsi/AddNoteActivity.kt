package com.example.responsi // Ganti dengan nama package Anda

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.responsi.R

class AddNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val etTitle: EditText = findViewById(R.id.et_title)
        val etContent: EditText = findViewById(R.id.et_content)
        val spinnerPriority: Spinner = findViewById(R.id.spinner_priority)
        val btnSave: Button = findViewById(R.id.btn_save)

        btnSave.setOnClickListener {
            val title = etTitle.text.toString()
            val content = etContent.text.toString()
            val priority = spinnerPriority.selectedItem.toString()

            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Judul dan Isi tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else {
                // Buat catatan baru dan simpan di Repository
                val newNote = Note(title, content, priority)
                NoteRepository.addNote(newNote)

                // Tutup halaman ini dan kembali ke MainActivity
                finish()
            }
        }
    }
}