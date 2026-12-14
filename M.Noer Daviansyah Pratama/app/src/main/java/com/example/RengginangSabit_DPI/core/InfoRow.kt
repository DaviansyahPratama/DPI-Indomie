package com.example.RengginangSabit_DPI.core

/**
 * Model data generik untuk baris list (dipakai di Notifikasi, Stok, QC, Bantuan).
 */
data class InfoRow(
    val icon: String,
    val title: String,
    val subtitle: String,
    val badge: String = "",
    val badgeColor: String = "#FF6B00"
)
