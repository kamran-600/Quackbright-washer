package com.user.carwash_washer.ui.language

import android.content.Intent
import android.os.Bundle
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivityLanguageBinding
import com.user.carwash_washer.ui.login.LoginActivity
import com.user.carwash_washer.util.statusBarTransparentWithBlackIcons

class LanguageActivity : BaseActivity() {
    lateinit var binding: ActivityLanguageBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLanguageBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        statusBarTransparentWithBlackIcons()
    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.tvContinue.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )
        }
    }
}