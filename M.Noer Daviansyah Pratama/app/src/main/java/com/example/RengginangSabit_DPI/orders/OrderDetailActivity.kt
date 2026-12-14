package com.example.RengginangSabit_DPI.orders

import android.graphics.Color
import android.view.View
import android.widget.Toast
import androidx.core.content.ContextCompat
import com.example.RengginangSabit_DPI.R
import com.example.RengginangSabit_DPI.core.BaseActivity
import com.example.RengginangSabit_DPI.core.DatabaseHelper
import com.example.RengginangSabit_DPI.databinding.ActivityOrderDetailBinding

/**
 * Halaman Detail Pesanan (dibuka dari Bottom Sheet di OrdersFragment).
 */
class OrderDetailActivity : BaseActivity<ActivityOrderDetailBinding>(ActivityOrderDetailBinding::inflate) {

    companion object {
        const val EXTRA_ORDER_DB_ID = "extra_order_db_id"
    }

    private lateinit var dbHelper: DatabaseHelper
    private var orderDbId: Long = -1

    override fun setupViews() {
        setupToolbar(binding.toolbar, "Detail Pesanan", showBackButton = true)
        dbHelper = DatabaseHelper(this)
        orderDbId = intent.getLongExtra(EXTRA_ORDER_DB_ID, -1)

        if (!showOrder()) {
            Toast.makeText(this, "Pesanan tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        binding.btnNextStatus.setOnClickListener {
            val order = findOrder() ?: return@setOnClickListener
            val nextStatus = when (order.status) {
                "Baru" -> "Diproses"
                "Diproses" -> "Selesai"
                else -> null
            }
            if (nextStatus == null) {
                Toast.makeText(this, "Pesanan sudah selesai", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            dbHelper.updateOrder(order.dbId, order.id, order.customerName, order.orderDate, order.quantityKg, order.totalPrice, nextStatus)
            Toast.makeText(this, "Status diubah menjadi $nextStatus", Toast.LENGTH_SHORT).show()
            showOrder()
        }
    }

    private fun findOrder(): Order? = dbHelper.getAllOrders().find { it.dbId == orderDbId }

    private fun showOrder(): Boolean {
        val order = findOrder() ?: return false
        binding.apply {
            tvDetailCode.text = order.id
            tvDetailCustomer.text = order.customerName
            tvDetailStatus.text = order.status
            tvDetailStatus.setBackgroundColor(
                when (order.status) {
                    "Baru" -> Color.parseColor("#2196F3")
                    "Diproses" -> Color.parseColor("#E89B2C")
                    "Selesai" -> Color.parseColor("#27AE60")
                    else -> Color.parseColor("#757575")
                }
            )
            tvDetailDate.text = order.orderDate
            tvDetailQty.text = "${order.quantityKg} kg"
            tvDetailUnitPrice.text = "Rp 50.000"
            tvDetailTotal.text = order.totalPrice

            val level = when (order.status) { "Baru" -> 1; "Diproses" -> 2; "Selesai" -> 3; else -> 0 }
            val active = ContextCompat.getColor(this@OrderDetailActivity, R.color.status_green)
            val inactive = ContextCompat.getColor(this@OrderDetailActivity, R.color.text_secondary)
            listOf(tvStepBaru, tvStepProses, tvStepSelesai).forEachIndexed { index, step ->
                val done = index < level
                step.setTextColor(if (done) active else inactive)
                step.text = (if (done) "● " else "○ ") + step.text.toString().drop(2)
            }
            btnNextStatus.visibility = if (order.status == "Selesai") View.GONE else View.VISIBLE
        }
        return true
    }
}
