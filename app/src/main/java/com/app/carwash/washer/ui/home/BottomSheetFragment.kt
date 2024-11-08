package com.app.carwash.washer.ui.home

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.app.carwash.washer.MainActivity
import com.app.carwash.washer.R
import com.app.carwash.washer.adapter.CancleBookingReasonAdapter
import com.app.carwash.washer.databinding.BookingCancleDialogBinding
import com.app.carwash.washer.databinding.FragmentBottomSheetBinding
import com.app.carwash.washer.util.moveActivityWithNoF
import com.bumptech.glide.Glide
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class BottomSheetFragment : BottomSheetDialogFragment() {
    private lateinit var binding: FragmentBottomSheetBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentBottomSheetBinding.inflate(layoutInflater)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initControl()
        initView()

    }

    private fun initView() {

    }

    private fun initControl() {

        binding.rvCancelationReason.adapter = CancleBookingReasonAdapter()
        val dialogBinding = BookingCancleDialogBinding.inflate(layoutInflater)

        Glide.with(this)
            .asGif()
            .load(R.drawable.success_gif)
            .into(dialogBinding.ivSuccessGif)
        binding.btnSubmitCancle.setOnClickListener {


            val dialogBuilder = MaterialAlertDialogBuilder(requireContext())
            val builder = dialogBuilder
                .setView(dialogBinding.root)
                .create()
            //dialogBuilder?.setBackground()
            builder.window?.setBackgroundDrawableResource(android.R.color.transparent);
            builder.show()

            Handler(Looper.getMainLooper()).postDelayed({
                builder.dismiss()
                startActivity(Intent(requireContext(), HomeActivity::class.java))
            }, 3000)

        }

    }
}



