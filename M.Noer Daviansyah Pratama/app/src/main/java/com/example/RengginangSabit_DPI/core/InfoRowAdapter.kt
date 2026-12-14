package com.example.RengginangSabit_DPI.core

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.RengginangSabit_DPI.databinding.ItemInfoRowBinding

/**
 * Adapter RecyclerView generik untuk menampilkan List<InfoRow>.
 */
class InfoRowAdapter(
    private var items: List<InfoRow>,
    private val onItemClick: ((InfoRow) -> Unit)? = null
) : RecyclerView.Adapter<InfoRowAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemInfoRowBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemInfoRowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.apply {
            tvRowIcon.text = item.icon
            tvRowTitle.text = item.title
            tvRowSubtitle.text = item.subtitle
            if (item.badge.isEmpty()) {
                tvRowBadge.visibility = View.GONE
            } else {
                tvRowBadge.visibility = View.VISIBLE
                tvRowBadge.text = item.badge
                tvRowBadge.setBackgroundColor(Color.parseColor(item.badgeColor))
            }
            root.setOnClickListener { onItemClick?.invoke(item) }
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<InfoRow>) {
        items = newItems
        notifyDataSetChanged()
    }
}
