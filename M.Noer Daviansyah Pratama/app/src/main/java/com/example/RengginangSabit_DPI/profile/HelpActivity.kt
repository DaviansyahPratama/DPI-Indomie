package com.example.RengginangSabit_DPI.profile

import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.RengginangSabit_DPI.core.BaseActivity
import com.example.RengginangSabit_DPI.core.InfoRow
import com.example.RengginangSabit_DPI.core.InfoRowAdapter
import com.example.RengginangSabit_DPI.databinding.ActivityHelpBinding

class HelpActivity : BaseActivity<ActivityHelpBinding>(ActivityHelpBinding::inflate) {

    override fun setupViews() {
        setupToolbar(binding.toolbar, "Bantuan & FAQ", showBackButton = true)

        val items = listOf(

            InfoRow("❓", "Bagaimana cara menambah pesanan?", "Buka tab Pesanan, tekan tombol + lalu isi form pesanan."),
            InfoRow("❓", "Bagaimana cara mengubah status pesanan?", "Ketuk pesanan → Lihat Detail → Lanjutkan ke Status Berikutnya."),
            InfoRow("❓", "Bagaimana cara inspeksi QC?", "Dashboard → Kualitas QC → Inspeksi Baru (Kamera)."),
            InfoRow("❓", "Data tidak muncul saat offline?", "Aplikasi tetap memakai data SQLite lokal dan sinkron ke Supabase saat online."),
            InfoRow("📞", "Hubungi Admin", "WhatsApp: 0812-3456-7890 • Jam kerja 08.00–17.00 WIB")
        )

        binding.rvHelp.apply {
            layoutManager = LinearLayoutManager(this@HelpActivity)
            adapter = InfoRowAdapter(items) { item ->
                Toast.makeText(this@HelpActivity, item.subtitle, Toast.LENGTH_LONG).show()
            }
        }
    }
}
