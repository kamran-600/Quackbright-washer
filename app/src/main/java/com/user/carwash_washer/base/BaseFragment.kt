package com.user.carwash_washer.base

import android.os.Bundle
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.user.carwash_washer.util.SharedPreferenceUtil


abstract class BaseFragment: Fragment() {

    lateinit var sharedPreference: SharedPreferenceUtil
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        sharedPreference = SharedPreferenceUtil.getInstance(requireActivity())
    }



}