package com.example.responsi // Ganti dengan nama package Anda

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.responsi.R

class NoteAdapter(
    private val notes: List<Note>,
    private val onItemClick: (Int) -> Unit // Lambda untuk click listener
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    inner class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleTextView: TextView = itemView.findViewById(R.id.tv_note_title)
        val priorityTextView: TextView = itemView.findViewById(R.id.tv_note_priority)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_note, parent, false)
        return NoteViewHolder(view)
    }

    override fun getItemCount(): Int {
        return notes.size
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]
        holder.titleTextView.text = note.title
        holder.priorityTextView.text = "Prioritas: ${note.priority}"

        // Menangani klik item untuk pindah ke Halaman Detail
        holder.itemView.setOnClickListener {
            onItemClick(position) // Mengirim posisi/indeks yang diklik
        }
    }
}