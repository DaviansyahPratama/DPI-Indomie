package com.example.RengginangSabit_DPI.stock

import com.example.RengginangSabit_DPI.core.BaseActivity
import com.example.RengginangSabit_DPI.databinding.ActivityStockBinding
import com.google.android.material.tabs.TabLayoutMediator

/**
 * Halaman Stok Bahan dengan TabLayout (Tabbar) + ViewPager2.
 * Tab: Bahan Baku | Bumbu | Kemasan
 */
class StockActivity : BaseActivity<ActivityStockBinding>(ActivityStockBinding::inflate) {

    private val tabTitles = listOf("Bahan Baku", "Bumbu", "Kemasan")

    override fun setupViews() {
        setupToolbar(binding.toolbar, "Stok Bahan Baku", showBackButton = true)

        binding.viewPagerStock.adapter = StockPagerAdapter(this, tabTitles.size)

        TabLayoutMediator(binding.tabLayoutStock, binding.viewPagerStock) { tab, position ->
            tab.text = tabTitles[position]
        }.attach()
    }
}
