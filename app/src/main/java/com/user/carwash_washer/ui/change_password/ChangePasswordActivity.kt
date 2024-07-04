package com.user.carwash_washer.ui.change_password

import android.content.Intent
import android.os.Bundle
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivityChangePasswordBinding
import com.user.carwash_washer.ui.login.LoginActivity
import com.user.carwash_washer.util.statusBarTransparentWithBlackIcons

class ChangePasswordActivity : BaseActivity() {
    lateinit var binding: ActivityChangePasswordBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChangePasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        statusBarTransparentWithBlackIcons()

    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.imgBack.setOnClickListener { finish() }
        binding.tvSave.setOnClickListener{
            startActivity(Intent(this, LoginActivity::class.java))
            finishAffinity()
        }
    }
}