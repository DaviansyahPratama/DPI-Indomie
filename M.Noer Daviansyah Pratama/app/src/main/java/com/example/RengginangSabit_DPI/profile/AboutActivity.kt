package com.example.RengginangSabit_DPI.profile

import com.example.RengginangSabit_DPI.core.BaseActivity
import com.example.RengginangSabit_DPI.databinding.ActivityAboutBinding

class AboutActivity : BaseActivity<ActivityAboutBinding>(ActivityAboutBinding::inflate) {

    override fun setupViews() {
        setupToolbar(binding.toolbar, "Tentang Aplikasi", showBackButton = true)

        val versionName = try {
            packageManager.getPackageInfo(packageName, 0).versionName ?: "1.0"
        } catch (e: Exception) {
            "1.0"
        }
        binding.tvAppVersion.text = "Versi $versionName"
    }
}
