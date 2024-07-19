package com.user.carwash_washer.ui.home

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.user.carwash_washer.R
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivityHomeBinding
import com.user.carwash_washer.util.SharedPreferenceUtil
import com.user.carwash_washer.util.statusBarTransparentWithBlackIcons

class HomeActivity : BaseActivity() {
    lateinit var binding: ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        binding.bottomNavigationView.itemIconTintList = null
        replaceFragment(BookingFragment())
        SharedPreferenceUtil.getInstance(this).isUserLogin = 2
        statusBarTransparentWithBlackIcons()

    }

    override fun initViews() {


    }

    override fun initControl() {

        binding.bottomNavigationView.setOnNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.menu_booking -> {
                    replaceFragment(BookingFragment())

                }

                R.id.menu_earning -> {
                    replaceFragment(EarningsFragment())
                }

                R.id.menu_profile -> {
                    replaceFragment(ProfileFragment())
                }

            }
            true
        }

    }


    @SuppressLint("CommitTransaction")
    fun replaceFragment(fragment: Fragment) {
        val ft = supportFragmentManager.beginTransaction()
        ft.replace(R.id.frameHome, fragment).commit()
    }


    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        super.onBackPressed()
        // Finish all activities when back is pressed from HomeFragment
        finishAffinity()
    }
}