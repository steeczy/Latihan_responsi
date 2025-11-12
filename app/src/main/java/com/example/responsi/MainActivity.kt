package com.example.responsi // Ganti dengan nama package Anda

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.responsi.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var rvNotes: RecyclerView
    private lateinit var adapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvNotes = findViewById(R.id.rv_notes)
        val fabAddNote: FloatingActionButton = findViewById(R.id.fab_add_note)

        // Setup RecyclerView
        setupRecyclerView()

        // Setup FAB untuk pindah ke Halaman Tambah
        fabAddNote.setOnClickListener {
            startActivity(Intent(this, AddNoteActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh daftar setiap kali kembali ke halaman ini
        // (Misalnya setelah menambah data baru)
        adapter.notifyDataSetChanged()
    }

    private fun setupRecyclerView() {
        val noteList = NoteRepository.getAllNotes()
        adapter = NoteAdapter(noteList) { index ->
            // Logika saat item diklik: Pindah ke Halaman Detail
            val intent = Intent(this, NoteDetailActivity::class.java)
            intent.putExtra("NOTE_INDEX", index) // Kirim indeks catatan
            startActivity(intent)
        }

        rvNotes.layoutManager = LinearLayoutManager(this)
        rvNotes.adapter = adapter
    }
}