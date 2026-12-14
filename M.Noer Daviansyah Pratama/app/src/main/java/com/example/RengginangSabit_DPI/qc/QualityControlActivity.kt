package com.example.RengginangSabit_DPI.qc

import android.content.Intent
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.RengginangSabit_DPI.core.BaseActivity
import com.example.RengginangSabit_DPI.core.InfoRow
import com.example.RengginangSabit_DPI.core.InfoRowAdapter
import com.example.RengginangSabit_DPI.databinding.ActivityQualityControlBinding
import com.example.RengginangSabit_DPI.monitoring.DetailDataActivity

class QualityControlActivity : BaseActivity<ActivityQualityControlBinding>(ActivityQualityControlBinding::inflate) {

    override fun setupViews() {
        setupToolbar(binding.toolbar, "Kualitas QC", showBackButton = true)

        val inspections = listOf(
            InfoRow("✅", "Batch #B-1015 • Lini A", "Kadar air 9% • Warna merata", "Lolos", "#27AE60"),
            InfoRow("✅", "Batch #B-1014 • Lini C", "Kadar air 10% • Tekstur renyah", "Lolos", "#27AE60"),
            InfoRow("⚠️", "Batch #B-1013 • Lini A", "Pengeringan kurang 2 jam", "Ulang", "#E89B2C"),
            InfoRow("❌", "Batch #B-1012 • Lini B", "Bentuk retak > 15%", "Gagal", "#D9534F")
        )

        binding.rvInspections.apply {
            layoutManager = LinearLayoutManager(this@QualityControlActivity)
            adapter = InfoRowAdapter(inspections) { item ->
                Toast.makeText(this@QualityControlActivity, "${item.title} — ${item.badge}", Toast.LENGTH_SHORT).show()
            }
        }

        // Navigasi ke halaman kamera QC yang sudah ada
        binding.btnNewInspection.setOnClickListener {
            startActivity(Intent(this, DetailDataActivity::class.java))
        }
    }
}
