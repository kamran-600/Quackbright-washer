package com.user.carwash_washer.ui.login

import android.content.Intent
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.user.carwash_washer.ViewModel.M1ViewModel
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivityLoginBinding
import com.user.carwash_washer.ui.forget.ForgetPasswordActivity
import com.user.carwash_washer.ui.home.HomeActivity
import com.user.carwash_washer.util.ErrorUtil
import com.user.carwash_washer.util.ProgressDialogUtils
import com.user.carwash_washer.util.isValidMobile
import com.user.carwash_washer.util.showToast
import com.user.carwash_washer.util.statusBarTransparentWithBlackIcons

class LoginActivity : BaseActivity() {
    lateinit var binding: ActivityLoginBinding
    lateinit var model: M1ViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        observer()
        statusBarTransparentWithBlackIcons()

    }

    override fun initViews() {
        model = ViewModelProvider(this)[M1ViewModel::class.java]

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
            if (validation())
            {
                model.LoginHitApi(
                    language = 1,
                    country_code = binding.ccpLogin.selectedCountryCodeWithPlus.toString(),
                    mobile_number = binding.edPhoneNumber.text.toString(),
                    device_type = "1",
                    password = binding.etEnterYourPassword.text.toString(),
                    device_token = "qwertyuiop",
                    latitude = 28.207279.toString(),
                    longitude = 79.540710.toString()
                )

            }
        }
    }

    private fun observer() {
        model.logInResponse.observe(this)
        {
            //showToast(it.message.toString())
            sharedPreference.accessToken = it.data?.accessToken.toString()
            val ccpNamecode = binding.ccpLogin.selectedCountryCodeWithPlus.toString()
            val mobNum = binding.edPhoneNumber.text.toString()
            startActivity(
                Intent(
                    this,
                    HomeActivity::class.java
                )
            )
        }
        model.progress.observe(this) {
            if (it) {
                ProgressDialogUtils.getInstance().hideProgress()
                ProgressDialogUtils.getInstance().showProgress(this, false)
            } else {
                ProgressDialogUtils.getInstance().hideProgress()
            }
        }
        model.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }

    }
    private fun validation(): Boolean {
        if (binding.edPhoneNumber.text.toString().isNullOrEmpty()) {
            showToast("Please enter mobile number")
            return false
        }

        if (!binding.edPhoneNumber.text.toString().isValidMobile) {
            showToast("Please enter a valid mobile number")
            return false
        }
        if (binding.etEnterYourPassword.text.toString().isNullOrEmpty()) {
            showToast("Please enter your password")
            return false
        }

        return true
    }


}