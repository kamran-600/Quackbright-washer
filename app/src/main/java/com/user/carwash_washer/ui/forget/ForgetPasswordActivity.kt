package com.user.carwash_washer.ui.forget

import android.content.Intent
import android.os.Bundle
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivityForgetPasswordBinding
import com.user.carwash_washer.ui.otpverification.OtpVerificationActivity
import com.user.carwash_washer.util.statusBarTransparentWithBlackIcons

class ForgetPasswordActivity : BaseActivity() {
    lateinit var binding: ActivityForgetPasswordBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForgetPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        statusBarTransparentWithBlackIcons()
    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.imgBack.setOnClickListener { finish() }
        binding.tvContinue.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    OtpVerificationActivity::class.java
                )
            )
        }
    }
}