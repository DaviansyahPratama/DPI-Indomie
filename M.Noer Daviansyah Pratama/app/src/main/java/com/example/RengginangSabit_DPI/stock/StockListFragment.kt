package com.example.RengginangSabit_DPI.stock

import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.RengginangSabit_DPI.core.BaseFragment
import com.example.RengginangSabit_DPI.core.InfoRow
import com.example.RengginangSabit_DPI.core.InfoRowAdapter
import com.example.RengginangSabit_DPI.databinding.FragmentStockListBinding

/**
 * Isi setiap Tab pada StockActivity (kategori dikirim lewat arguments Bundle).
 */
class StockListFragment : BaseFragment<FragmentStockListBinding>(FragmentStockListBinding::inflate) {

    companion object {
        private const val ARG_CATEGORY = "arg_category"

        fun newInstance(category: Int) = StockListFragment().apply {
            arguments = Bundle().apply { putInt(ARG_CATEGORY, category) }
        }
    }

    override fun setupViews() {
        val category = arguments?.getInt(ARG_CATEGORY) ?: 0

        val items = when (category) {
            0 -> listOf(
                InfoRow("🌾", "Beras Ketan Putih", "Sisa 120 kg • Minimal 200 kg", "Menipis", "#D9534F"),
                InfoRow("🌾", "Beras Ketan Hitam", "Sisa 340 kg • Minimal 150 kg", "Aman", "#27AE60"),
                InfoRow("🛢️", "Minyak Goreng", "Sisa 80 liter • Minimal 50 liter", "Aman", "#27AE60")
            )
            1 -> listOf(
                InfoRow("🧄", "Bawang Putih", "Sisa 25 kg • Minimal 20 kg", "Aman", "#27AE60"),
                InfoRow("🧂", "Garam", "Sisa 8 kg • Minimal 10 kg", "Menipis", "#D9534F"),
                InfoRow("🦐", "Terasi Udang", "Sisa 12 kg • Minimal 10 kg", "Cukup", "#E89B2C")
            )
            else -> listOf(
                InfoRow("📦", "Plastik Kemasan 500 gr", "Sisa 1.200 pcs • Minimal 500 pcs", "Aman", "#27AE60"),
                InfoRow("🏷️", "Label Batch & Barcode", "Sisa 300 lembar • Minimal 400", "Menipis", "#D9534F"),
                InfoRow("📦", "Kardus Distribusi", "Sisa 90 pcs • Minimal 50 pcs", "Aman", "#27AE60")
            )
        }

        binding.rvStock.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = InfoRowAdapter(items) { item ->
                Toast.makeText(requireContext(), "${item.title}: ${item.subtitle}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
