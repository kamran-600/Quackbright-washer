package com.user.carwash_washer.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivitySplashBinding
import com.user.carwash_washer.ui.language.LanguageActivity
import com.user.carwash_washer.util.fullScreen

@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity() {
    lateinit var binding: ActivitySplashBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        fullScreen()

    }

    override fun initViews() {
        Handler(Looper.getMainLooper()).postDelayed({
                 startActivity(Intent(this,LanguageActivity::class.java))
            finish()
        }, 3000)



    }

    override fun initControl() {
    }
}