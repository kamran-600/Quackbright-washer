package com.app.carwash.washer.ui.change_password

import android.content.Intent
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.app.carwash.washer.databinding.ActivityChangePasswordBinding
import com.app.carwash.washer.ViewModel.M1ViewModel
import com.app.carwash.washer.base.BaseActivity
import com.app.carwash.washer.ui.login.LoginActivity
import com.app.carwash.washer.util.ErrorUtil
import com.app.carwash.washer.util.ProgressDialogUtils
import com.app.carwash.washer.util.SharedPreferenceUtil
import com.app.carwash.washer.util.showToast
import com.app.carwash.washer.util.statusBarTransparentWithBlackIcons

class ChangePasswordActivity : BaseActivity() {
    lateinit var binding: ActivityChangePasswordBinding
    lateinit var model: M1ViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChangePasswordBinding.inflate(layoutInflater)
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
        binding.imgBack.setOnClickListener { finish() }
        binding.tvSave.setOnClickListener{
            if (isValidation())
            {
                model.ChangePasswordApi(access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                    new_password = binding.etEnterYourPassword.text.toString(),
                    confirm_new_password = binding.edConfirmPassword.text.toString())

            }
        }
    }

    private fun observer() {
        model.changePasswordResponse.observe(this)
        {
            showToast(it.message.toString())
            startActivity(Intent(this, LoginActivity::class.java))
            finishAffinity()        }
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

    private fun isValidation(): Boolean {
        if (binding.etEnterYourPassword.text.toString().isEmpty() || (binding.etEnterYourPassword.text?.length!! < 2 || binding.etEnterYourPassword.text?.length!! > 16)
        ) {
            showToast("Enter Password")
            return false
      /*  } else if (!binding.etEnterYourPassword.text.toString().isValidPassword) {
            showToast("Enter Valid Password")
            return false*/
        }  else if (binding.edConfirmPassword.text.toString().isEmpty()) {
            showToast("Enter Confirm Password")
            return false
        } else if (!binding.edConfirmPassword.text.toString().equals(binding.etEnterYourPassword.text.toString().trim())) {
            showToast("Password Not Matched")
            return false
        }
        return true
    }


}