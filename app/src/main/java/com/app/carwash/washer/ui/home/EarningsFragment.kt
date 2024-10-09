package com.app.carwash.washer.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.app.carwash.washer.databinding.FragmentEarningsBinding
import com.app.carwash.washer.ui.motivational_program.MotivationalProgramDetailsActivity

class EarningsFragment : Fragment() {
    lateinit var binding: FragmentEarningsBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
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

        binding.seekBar.isEnabled = false

        binding.btnMoreDetails.setOnClickListener {
            startActivity(Intent(requireContext(), MotivationalProgramDetailsActivity::class.java))
        }


    }

    private fun initControl() {

    }

    private fun observer() {

    }


}