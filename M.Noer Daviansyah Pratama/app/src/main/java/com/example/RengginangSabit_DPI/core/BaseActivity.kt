package com.example.RengginangSabit_DPI.core

import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewbinding.ViewBinding
import com.google.android.material.appbar.MaterialToolbar

abstract class BaseActivity<VB : ViewBinding>(
    private val bindingFactory: (LayoutInflater) -> VB
) : AppCompatActivity() {

    protected lateinit var binding: VB

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeManager.applyTheme(this)
        super.onCreate(savedInstanceState)
        binding = bindingFactory(layoutInflater)
        setContentView(binding.root)
        applySystemBarInsets()

        setupViews()
    }

    abstract fun setupViews()

    /**
     * Android 15+ (targetSdk 35+) memaksa tampilan edge-to-edge sehingga Toolbar
     * tertimpa status bar. Fungsi ini menambahkan padding sesuai tinggi status bar
     * & navigation bar ke root layout semua Activity.
     */
    private fun applySystemBarInsets() {
        val root = binding.root
        val startLeft = root.paddingLeft
        val startTop = root.paddingTop
        val startRight = root.paddingRight
        val startBottom = root.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            view.setPadding(startLeft + bars.left, startTop + bars.top, startRight + bars.right, startBottom + bars.bottom)
            insets
        }
    }

    // Utility opsional untuk mempermudah setup Toolbar di Activity mana saja
    protected fun setupToolbar(toolbar: MaterialToolbar, title: String, showBackButton: Boolean = true) {
        setSupportActionBar(toolbar)
        supportActionBar?.title = title
        if (showBackButton) {
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
            toolbar.setNavigationOnClickListener {
                onBackPressedDispatcher.onBackPressed()
            }
        }
    }
}
