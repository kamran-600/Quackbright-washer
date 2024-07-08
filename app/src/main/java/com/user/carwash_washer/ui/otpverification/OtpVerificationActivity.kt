package com.user.carwash_washer.ui.otpverification

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.user.carwash_washer.ViewModel.M1ViewModel
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivityOtpVerificationBinding
import com.user.carwash_washer.ui.change_password.ChangePasswordActivity
import com.user.carwash_washer.util.ErrorUtil
import com.user.carwash_washer.util.ProgressDialogUtils
import com.user.carwash_washer.util.SharedPreferenceUtil
import com.user.carwash_washer.util.showToast
import com.user.carwash_washer.util.statusBarTransparentWithBlackIcons

class OtpVerificationActivity : BaseActivity() {
    lateinit var binding: ActivityOtpVerificationBinding
    lateinit var model: M1ViewModel
    lateinit var timer: CountDownTimer
    var ccp = ""
    var mobnum = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOtpVerificationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        observer()
        startTimer()
        statusBarTransparentWithBlackIcons()

    }

    override fun initViews() {
        model = ViewModelProvider(this)[M1ViewModel::class.java]
        if (intent.hasExtra("mobnum")) {
            ccp = intent.getStringExtra("ccp").toString()
            mobnum = intent.getStringExtra("mobnum").toString()
            binding.tvEntertheOTPsent.text = "Enter the OTP sent to $ccp $mobnum"
        }


    }

    override fun initControl() {
        binding.imgBack.setOnClickListener { finish() }
        binding.tvVerify.setOnClickListener {
            if (isValidation())
            {
                model.VerifyOtpApi(
                    access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                    otp = binding.pinview.text.toString()
                )

            }
        }

        binding.tvResendOTP.setOnClickListener { model.ForgetPassApi(
            mobile_number =mobnum ,
            country_code =ccp
        ) }
    }

    private fun observer() {
        model.verifyotpresponse.observe(this)
        {
            showToast(it.message.toString())
            sharedPreference.accessToken = it.data?.accessToken.toString()
            startActivity(
                Intent(
                    this,
                    ChangePasswordActivity::class.java
                )
            )
        }
        model.forgetPasswordResponse.observe(this)
        {
            sharedPreference.accessToken=it.data?.accessToken.toString()
            startTimer()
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

    private fun startTimer() {
        binding.tvResendOTP.isClickable=false
        binding.tvResendOTP.text = "Resend OTP in"
        binding.tvOtpTimer.visibility = View.VISIBLE


        timer = object : CountDownTimer(60000, 1000) {

            override fun onTick(millisUntilFinished: Long) {
                // time--
                val time1 = millisUntilFinished / 1000

                //makeMeTwoDigits(time, millisUntilFinished)
                makeMeTwoDigits(time1)
                //here you can have your logic to set text to edittext
            }

            override fun onFinish() {
                binding.tvResendOTP.isClickable=true
                binding.tvResendOTP.text = "Resend OTP"
                binding.tvOtpTimer.visibility = View.GONE
            }
        }.start()
    }
    fun makeMeTwoDigits(n: Long) {
        if (n.toString().length < 2) {
            binding.tvOtpTimer.text = "00:" + "0$n"
        } else {
            if (binding.tvOtpTimer != null) {
                n.let {
                    binding.tvOtpTimer.text = "00:" + "$n"
                }
            }
        }
    }

    private fun isValidation(): Boolean {
        if (binding.pinview.text.toString().isEmpty()) {
            Toast.makeText(applicationContext, "Please enter Pin", Toast.LENGTH_SHORT)
                .show()
            return false
        }
        return true
    }



}