package com.user.carwash_washer.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.widget.VideoView
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivitySplashBinding
import com.user.carwash_washer.ui.home.HomeActivity
import com.user.carwash_washer.ui.language.LanguageActivity
import com.user.carwash_washer.ui.login.LoginActivity
import com.user.carwash_washer.util.SharedPreferenceUtil
import com.user.carwash_washer.util.fullScreen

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


