package com.example.responsi // Ganti dengan nama package Anda

import java.io.Serializable

// Serializable agar bisa dikirim antar Activity lewat Intent
data class Note(
    val title: String,
    val content: String,
    val priority: String
) : Serializable