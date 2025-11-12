package com.example.responsi // Ganti dengan nama package Anda

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.responsi.R

class NoteDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_note_detail)

        val tvTitle: TextView = findViewById(R.id.tv_detail_title)
        val tvPriority: TextView = findViewById(R.id.tv_detail_priority)
        val tvContent: TextView = findViewById(R.id.tv_detail_content)

        // Ambil indeks yang dikirim dari MainActivity
        val index = intent.getIntExtra("NOTE_INDEX", -1)

        if (index == -1) {
            // Jika terjadi error (seharusnya tidak)
            Toast.makeText(this, "Error: Catatan tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            // Ambil catatan dari Repository berdasarkan indeks
            val note = NoteRepository.getNoteByIndex(index)

            if (note != null) {
                tvTitle.text = note.title
                tvPriority.text = "Prioritas: ${note.priority}"
                tvContent.text = note.content
            }
        }
    }
}