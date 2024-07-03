package com.user.carwash_washer.ui.login

import android.content.Intent
import android.os.Bundle
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivityLoginBinding
import com.user.carwash_washer.ui.forget.ForgetPasswordActivity
import com.user.carwash_washer.ui.home.HomeActivity
import com.user.carwash_washer.util.statusBarTransparentWithBlackIcons

class LoginActivity : BaseActivity() {
    lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        statusBarTransparentWithBlackIcons()

    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.tvForgetPassword.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    ForgetPasswordActivity::class.java
                )
            )
        }
        binding.tvSignIn.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    HomeActivity::class.java
                )
            )
        }
    }
}