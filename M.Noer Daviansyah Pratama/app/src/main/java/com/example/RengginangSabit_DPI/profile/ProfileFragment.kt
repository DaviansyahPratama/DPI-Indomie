package com.example.RengginangSabit_DPI.profile

import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.example.RengginangSabit_DPI.auth.LoginActivity
import com.example.RengginangSabit_DPI.core.BaseFragment
import com.example.RengginangSabit_DPI.core.ThemeManager
import com.example.RengginangSabit_DPI.databinding.FragmentProfileBinding

class ProfileFragment : BaseFragment<FragmentProfileBinding>(FragmentProfileBinding::inflate) {

    override fun setupViews() {
        // 1. Setup Toolbar
        setupToolbar(binding.toolbar, "Profil Saya", showBackButton = false)

        // 2. Setup Switch Dark Mode
        binding.switchDarkMode.isChecked = ThemeManager.isDarkMode(requireContext())
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            ThemeManager.setDarkMode(requireContext(), isChecked)
        }

        // 2b. Menu halaman pengaturan akun
        binding.tvEditProfile.setOnClickListener {
            startActivity(Intent(requireContext(), EditProfileActivity::class.java))
        }
        binding.tvChangePassword.setOnClickListener {
            startActivity(Intent(requireContext(), ChangePasswordActivity::class.java))
        }
        binding.tvHelp.setOnClickListener {
            startActivity(Intent(requireContext(), HelpActivity::class.java))
        }
        binding.tvAbout.setOnClickListener {
            startActivity(Intent(requireContext(), AboutActivity::class.java))
        }

        // 3. Event Klik Buka Website Vercel Rengginang Sabit
        binding.tvWebsite.setOnClickListener {
            openWebPage("https://rengginangsabit.vercel.app")
        }

        // 4. Event Klik Keluar Aplikasi
        binding.tvLogout.setOnClickListener {
            Toast.makeText(requireContext(), "Berhasil Keluar", Toast.LENGTH_SHORT).show()
            val sharedPref = requireActivity().getSharedPreferences("USER_SESSION", Context.MODE_PRIVATE)
            val editor = sharedPref.edit()
            editor.putBoolean("isLogin", false)
            editor.apply()

            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            requireActivity().finish()
        }
    }

    override fun onResume() {
        super.onResume()
        // Tampilkan data profil terbaru dari sesi (setelah Edit Profil)
        val session = requireActivity().getSharedPreferences("USER_SESSION", Context.MODE_PRIVATE)
        session.getString("KEY_NAME", null)?.let { binding.tvProfileName.text = it }
        session.getString("KEY_ROLE", null)?.let { binding.tvProfileRole.text = it }
    }

    // Fungsi Helper untuk membuka Website di WebViewActivity
    private fun openWebPage(url: String) {
        val intent = Intent(requireContext(), WebViewActivity::class.java).apply {
            putExtra("EXTRA_URL", url)
        }
        startActivity(intent)
    }
}
