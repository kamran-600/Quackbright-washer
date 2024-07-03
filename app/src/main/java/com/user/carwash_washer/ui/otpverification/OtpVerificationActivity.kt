package com.user.carwash_washer.ui.otpverification

import android.content.Intent
import android.os.Bundle
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivityOtpVerificationBinding
import com.user.carwash_washer.ui.change_password.ChangePasswordActivity
import com.user.carwash_washer.util.statusBarTransparentWithBlackIcons

class OtpVerificationActivity : BaseActivity() {
    lateinit var binding: ActivityOtpVerificationBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOtpVerificationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        statusBarTransparentWithBlackIcons()

    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.imgBack.setOnClickListener { finish() }
        binding.tvVerify.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    ChangePasswordActivity::class.java
                )
            )
        }
    }
}