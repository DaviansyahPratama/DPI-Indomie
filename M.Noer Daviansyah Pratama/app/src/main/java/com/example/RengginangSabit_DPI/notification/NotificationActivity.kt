package com.example.RengginangSabit_DPI.notification

import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.RengginangSabit_DPI.core.BaseActivity
import com.example.RengginangSabit_DPI.core.InfoRow
import com.example.RengginangSabit_DPI.core.InfoRowAdapter
import com.example.RengginangSabit_DPI.databinding.ActivityNotificationBinding

class NotificationActivity : BaseActivity<ActivityNotificationBinding>(ActivityNotificationBinding::inflate) {

    override fun setupViews() {
        setupToolbar(binding.toolbar, "Notifikasi", showBackButton = true)

        val items = listOf(

            InfoRow("🛒", "Pesanan baru masuk", "Agen Sembako Gurih memesan 120 kg", "Baru", "#2196F3"),
            InfoRow("🌡️", "Suhu oven Lini A tinggi", "Suhu mencapai 78°C, cek pengeringan", "Penting", "#D9534F"),
            InfoRow("📦", "Stok beras ketan menipis", "Sisa 120 kg, segera lakukan restok", "Stok", "#E89B2C"),
            InfoRow("✅", "Inspeksi QC selesai", "Batch #B-1015 lolos uji kualitas", "QC", "#27AE60"),
            InfoRow("📊", "Laporan mingguan siap", "Total produksi minggu ini 1.600 kg", "Info", "#757575")
        )

        binding.rvNotifications.apply {
            layoutManager = LinearLayoutManager(this@NotificationActivity)
            adapter = InfoRowAdapter(items) { item ->
                Toast.makeText(this@NotificationActivity, item.title, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
