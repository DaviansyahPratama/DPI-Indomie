package com.example.RengginangSabit_DPI.profile

import android.content.Context
import android.widget.Toast
import com.example.RengginangSabit_DPI.core.BaseActivity
import com.example.RengginangSabit_DPI.core.DatabaseHelper
import com.example.RengginangSabit_DPI.databinding.ActivityChangePasswordBinding

class ChangePasswordActivity : BaseActivity<ActivityChangePasswordBinding>(ActivityChangePasswordBinding::inflate) {

    override fun setupViews() {
        setupToolbar(binding.toolbar, "Ubah Password", showBackButton = true)

        binding.btnChangePassword.setOnClickListener {
            val oldPass = binding.etOldPassword.text.toString().trim()
            val newPass = binding.etNewPassword.text.toString().trim()
            val confirm = binding.etConfirmNewPassword.text.toString().trim()

            when {
                oldPass.isEmpty() || newPass.isEmpty() || confirm.isEmpty() ->
                    Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show()
                newPass.length < 6 ->
                    binding.etNewPassword.error = "Minimal 6 karakter"
                newPass != confirm ->
                    binding.etConfirmNewPassword.error = "Konfirmasi password tidak cocok"
                else -> changePassword(oldPass, newPass)
            }
        }
    }

    private fun changePassword(oldPass: String, newPass: String) {
        val session = getSharedPreferences("USER_SESSION", Context.MODE_PRIVATE)
        val username = session.getString("KEY_USERNAME", "") ?: ""
        val dbHelper = DatabaseHelper(this)

        if (username.isEmpty() || !dbHelper.checkUserLogin(username, oldPass)) {
            binding.etOldPassword.error = "Password lama salah"
            return
        }

        dbHelper.updateUserPassword(username, newPass)
        Toast.makeText(this, "Password berhasil diubah!", Toast.LENGTH_SHORT).show()
        finish()
    }
}
