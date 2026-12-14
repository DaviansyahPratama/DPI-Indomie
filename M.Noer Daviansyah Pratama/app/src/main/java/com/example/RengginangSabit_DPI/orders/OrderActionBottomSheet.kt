package com.example.RengginangSabit_DPI.orders

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import com.example.RengginangSabit_DPI.databinding.BottomSheetOrderActionBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

/**
 * Bottom Sheet pilihan aksi pesanan (Detail / Edit / Hapus).
 * Hasil pilihan dikirim ke OrdersFragment memakai Fragment Result API.
 */
class OrderActionBottomSheet : BottomSheetDialogFragment() {

    companion object {
        const val TAG = "OrderActionBottomSheet"
        const val REQUEST_KEY = "order_action_request"
        const val RESULT_ACTION = "result_action"
        const val RESULT_DB_ID = "result_db_id"
        const val ACTION_DETAIL = "detail"
        const val ACTION_EDIT = "edit"
        const val ACTION_DELETE = "delete"

        private const val ARG_DB_ID = "arg_db_id"
        private const val ARG_CODE = "arg_code"
        private const val ARG_CUSTOMER = "arg_customer"

        fun newInstance(order: Order) = OrderActionBottomSheet().apply {
            arguments = bundleOf(
                ARG_DB_ID to order.dbId,
                ARG_CODE to order.id,
                ARG_CUSTOMER to order.customerName
            )
        }
    }

    private var _binding: BottomSheetOrderActionBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = BottomSheetOrderActionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val dbId = arguments?.getLong(ARG_DB_ID) ?: -1L

        binding.tvSheetTitle.text = arguments?.getString(ARG_CODE) ?: ""
        binding.tvSheetSubtitle.text = arguments?.getString(ARG_CUSTOMER) ?: ""

        binding.btnSheetDetail.setOnClickListener { sendResult(ACTION_DETAIL, dbId) }
        binding.btnSheetEdit.setOnClickListener { sendResult(ACTION_EDIT, dbId) }
        binding.btnSheetDelete.setOnClickListener { sendResult(ACTION_DELETE, dbId) }
    }

    private fun sendResult(action: String, dbId: Long) {
        parentFragmentManager.setFragmentResult(REQUEST_KEY, bundleOf(RESULT_ACTION to action, RESULT_DB_ID to dbId))
        dismiss()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
