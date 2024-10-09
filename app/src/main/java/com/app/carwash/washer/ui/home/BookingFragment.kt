package com.app.carwash.washer.ui.home

import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.CountDownTimer
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.core.widget.ImageViewCompat
import androidx.lifecycle.ViewModelProvider
import com.app.carwash.washer.R
import com.app.carwash.washer.databinding.FragmentBookingBinding
import com.bumptech.glide.Glide
import com.app.carwash.washer.ViewModel.M1ViewModel
import com.app.carwash.washer.util.ErrorUtil
import com.app.carwash.washer.util.ProgressDialogUtils
import com.app.carwash.washer.util.SharedPreferenceUtil

class BookingFragment : Fragment() {
    lateinit var binding: FragmentBookingBinding
    lateinit var model: M1ViewModel


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        // Inflate the layout for this fragment
        binding = FragmentBookingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
        initControl()
        observer()

    }

    private fun observer() {

    }

    private fun initControl() {

    }

    private fun initView() {
        model = ViewModelProvider(this)[M1ViewModel::class.java]


    }


}