package com.user.carwash_washer.ui.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.user.carwash_washer.R
import com.user.carwash_washer.databinding.FragmentBookingBinding
import com.user.carwash_washer.databinding.FragmentEarningsBinding

class EarningsFragment : Fragment() {
    lateinit var binding: FragmentEarningsBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentEarningsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
        initControl()
        observer()
    }

    private fun initView() {

    }

    private fun initControl() {

    }

    private fun observer() {

    }


}