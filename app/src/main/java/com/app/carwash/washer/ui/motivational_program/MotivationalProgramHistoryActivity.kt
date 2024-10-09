package com.app.carwash.washer.ui.motivational_program

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.carwash.washer.R
import com.app.carwash.washer.adapter.CustomerRatingSummaryAdapter
import com.app.carwash.washer.adapter.MotivationalProgramHistoryAdapter
import com.app.carwash.washer.base.BaseActivity
import com.app.carwash.washer.databinding.ActivityCustomerRatingSummaryBinding
import com.app.carwash.washer.databinding.ActivityMotivationalProgramHistoryBinding
import com.app.carwash.washer.util.statusBarTransparent

class MotivationalProgramHistoryActivity  : BaseActivity() {

    private lateinit var binding: ActivityMotivationalProgramHistoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMotivationalProgramHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        statusBarTransparent()

        initViews()
        initControl()


    }

    override fun initViews() {
        binding.rvHistory.adapter = MotivationalProgramHistoryAdapter()
    }

    override fun initControl() {

        binding.imgBack.setOnClickListener {
            finish()
        }
    }
}