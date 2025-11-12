package com.example.responsi // Ganti dengan nama package Anda

// Menggunakan 'object' untuk membuatnya menjadi Singleton
object NoteRepository {

    // Data akan disimpan di sini, di dalam memori
    private val noteList = ArrayList<Note>()

    // Fungsi untuk menambah catatan baru
    fun addNote(note: Note) {
        noteList.add(note)
    }

    // Fungsi untuk mengambil semua catatan
    fun getAllNotes(): List<Note> {
        return noteList
    }

    // Fungsi untuk mengambil satu catatan berdasarkan indeks
    // (Akan kita gunakan untuk halaman Detail)
    fun getNoteByIndex(index: Int): Note? {
        if (index < 0 || index >= noteList.size) {
            return null
        }
        return noteList[index]
    }
}