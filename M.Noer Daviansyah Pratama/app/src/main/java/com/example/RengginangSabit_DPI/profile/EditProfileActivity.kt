package com.example.RengginangSabit_DPI.profile

import android.content.Context
import android.widget.Toast
import com.example.RengginangSabit_DPI.core.BaseActivity
import com.example.RengginangSabit_DPI.core.DatabaseHelper
import com.example.RengginangSabit_DPI.databinding.ActivityEditProfileBinding

class EditProfileActivity : BaseActivity<ActivityEditProfileBinding>(ActivityEditProfileBinding::inflate) {

    override fun setupViews() {
        setupToolbar(binding.toolbar, "Edit Profil", showBackButton = true)

        val session = getSharedPreferences("USER_SESSION", Context.MODE_PRIVATE)
        binding.etEditName.setText(session.getString("KEY_NAME", "Daviansyah Pratama"))
        binding.etEditPhone.setText(session.getString("KEY_PHONE", ""))
        binding.etEditRole.setText(session.getString("KEY_ROLE", "Android Developer"))

        binding.btnSaveProfile.setOnClickListener {
            val name = binding.etEditName.text.toString().trim()
            val phone = binding.etEditPhone.text.toString().trim()
            val role = binding.etEditRole.text.toString().trim()

            if (name.isEmpty()) {
                binding.etEditName.error = "Nama wajib diisi"
                return@setOnClickListener
            }

            session.edit()
                .putString("KEY_NAME", name)
                .putString("KEY_PHONE", phone)
                .putString("KEY_ROLE", role)
                .apply()

            val username = session.getString("KEY_USERNAME", "") ?: ""
            if (username.isNotEmpty()) {
                DatabaseHelper(this).updateUserProfile(username, name, phone)
            }

            Toast.makeText(this, "Profil berhasil diperbarui!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
