package com.app.carwash.washer.ui.motivational_program

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.carwash.washer.R
import com.app.carwash.washer.adapter.CustomerRatingSummaryAdapter
import com.app.carwash.washer.base.BaseActivity
import com.app.carwash.washer.databinding.ActivityCustomerRatingSummaryBinding
import com.app.carwash.washer.util.statusBarTransparent

class CustomerRatingSummaryActivity : BaseActivity() {

    private lateinit var binding: ActivityCustomerRatingSummaryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCustomerRatingSummaryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        statusBarTransparent()

        initViews()
        initControl()


    }

    override fun initViews() {
        binding.rvCustomerRatingSummary.adapter = CustomerRatingSummaryAdapter()


    }

    override fun initControl() {
        binding.showHistory.setOnClickListener {
            startActivity(Intent(this, MotivationalProgramHistoryActivity::class.java))
        }

        binding.imgBack.setOnClickListener {
            finish()
        }
    }
}