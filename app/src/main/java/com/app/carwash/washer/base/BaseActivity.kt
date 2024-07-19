package com.app.carwash.washer.base

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.app.carwash.washer.util.SharedPreferenceUtil


abstract class BaseActivity : AppCompatActivity(){

    lateinit var sharedPreference: SharedPreferenceUtil

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        sharedPreference = SharedPreferenceUtil.getInstance(this)
    }

    abstract fun initViews()
    abstract fun initControl()

}