package com.example.RengginangSabit_DPI.monitoring

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Environment
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.RengginangSabit_DPI.auth.LoginActivity
import com.example.RengginangSabit_DPI.core.BaseActivity
import com.example.RengginangSabit_DPI.databinding.ActivityDetailDataBinding
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DetailDataActivity : BaseActivity<ActivityDetailDataBinding>(ActivityDetailDataBinding::inflate) {

    private var photoUri: Uri? = null
    private var currentPhotoPath: String? = null

    // Register ActivityResultLauncher untuk Mengambil Foto Kamera
    private val takePictureLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { isSuccess ->
        if (isSuccess && photoUri != null) {
            binding.imgQcPhoto.apply {
                setImageURI(photoUri)
                imageTintList = null // Hapus tint warna placeholder
            }
            val timeStamp = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date())
            binding.tvQcPhotoTimestamp.text = "Foto Inspeksi QC Lini A diambil pada: $timeStamp WIB"
            Toast.makeText(this, "Foto Inspeksi QC Berhasil Diambil!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Gagal mengambil foto atau dibatalkan.", Toast.LENGTH_SHORT).show()
        }
    }

    // Register ActivityResultLauncher untuk Izin Kamera
    private val requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            launchCamera()
        } else {
            Toast.makeText(this, "Izin kamera dibutuhkan untuk foto inspeksi QC!", Toast.LENGTH_LONG).show()
        }
    }

    override fun setupViews() {
        // 1. Setup Toolbar
        setupToolbar(binding.toolbar, title = "Lini Produksi A", showBackButton = true)

        // 2. Event Listener Logout Toolbar
        binding.btnLogoutToolbar.setOnClickListener {
            logoutUser()
        }

        // 3. Event Listener Tombol Ambil Foto Kamera QC
        binding.btnTakeQcPhoto.setOnClickListener {
            checkCameraPermissionAndLaunch()
        }
    }

    private fun checkCameraPermissionAndLaunch() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            launchCamera()
        } else {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    private fun launchCamera() {
        try {
            val photoFile = createImageFile()
            val uri = FileProvider.getUriForFile(
                this,
                "${applicationContext.packageName}.fileprovider",
                photoFile
            )
            photoUri = uri
            takePictureLauncher.launch(uri)
        } catch (e: Exception) {
            Toast.makeText(this, "Error membuka kamera: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun createImageFile(): File {
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        return File.createTempFile("QC_LINI_A_${timeStamp}_", ".jpg", storageDir).apply {
            currentPhotoPath = absolutePath
        }
    }

    private fun logoutUser() {
        val sharedPref = getSharedPreferences("USER_SESSION", Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putBoolean("isLogin", false)
        editor.apply()

        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
