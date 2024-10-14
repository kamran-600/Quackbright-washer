package com.app.carwash.washer.ui.motivational_program

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import com.app.carwash.washer.base.BaseActivity
import com.app.carwash.washer.databinding.ActivityMotivationalProgramDetailsBinding
import com.app.carwash.washer.util.showSuccessDialog
import com.app.carwash.washer.util.statusBarTransparent

class MotivationalProgramDetailsActivity : BaseActivity() {

    private lateinit var binding: ActivityMotivationalProgramDetailsBinding
    private var handler: Handler? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMotivationalProgramDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        statusBarTransparent()
        initViews()
        initControl()

    }

    override fun initViews() {

        binding.seekBar.isEnabled = false


        handler = Handler(Looper.getMainLooper())
        handler?.postDelayed({
            showSuccessDialog(
                this,
                "Congratulations!",
                "You have completed your motivational target!",
                CustomerRatingSummaryActivity()
            )
//            finish()
        },2000)




    }

    override fun onPause() {
        super.onPause()

        handler?.removeCallbacksAndMessages(null)
        handler = null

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