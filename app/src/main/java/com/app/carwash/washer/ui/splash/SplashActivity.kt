package com.app.carwash.washer.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.widget.VideoView
import com.app.carwash.washer.databinding.ActivitySplashBinding
import com.app.carwash.washer.base.BaseActivity
import com.app.carwash.washer.ui.home.HomeActivity
import com.app.carwash.washer.ui.language.LanguageActivity
import com.app.carwash.washer.ui.login.LoginActivity
import com.app.carwash.washer.util.SharedPreferenceUtil
import com.app.carwash.washer.util.fullScreen

@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity() {
    lateinit var binding: ActivitySplashBinding
    private lateinit var videoView: VideoView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        fullScreen()
        //  videoView = binding.videoView
        //  playVideo()

    }

    override fun initViews() {
    }

    override fun initControl() {
        Handler().postDelayed({
            if (SharedPreferenceUtil.getInstance(this).isUserLogin == 2) {
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            } else {
                if (SharedPreferenceUtil.getInstance(this).isLanguageSelected == 0)
                {
                    val intent = Intent(this, LanguageActivity::class.java)
                    startActivity(intent)
                    finish()
                }
                else if (SharedPreferenceUtil.getInstance(this).isLanguageSelected != null
                    && SharedPreferenceUtil.getInstance(this).isLanguageSelected!! > 0
                ) {
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {

                }

            }


        }, 3000)
    }


}


