package com.user.carwash_washer.ui.my_profile

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.user.carwash_washer.R
import com.user.carwash_washer.ViewModel.M1ViewModel
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivityMyProfileBinding
import com.user.carwash_washer.databinding.FragmentProfileBinding
import com.user.carwash_washer.util.ErrorUtil
import com.user.carwash_washer.util.ProgressDialogUtils
import com.user.carwash_washer.util.SharedPreferenceUtil
import com.user.carwash_washer.util.statusBarTransparentWithBlackIcons

class MyProfileActivity : BaseActivity() {
    lateinit var binding: ActivityMyProfileBinding
    lateinit var model: M1ViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityMyProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        observer()
        statusBarTransparentWithBlackIcons()
        binding.cclPersonalInfo.isVisible=true
        binding.cclBankInfo.isVisible=false
        binding.tvPersonalInfo.setBackgroundResource(R.drawable.project_btn_bg)
        binding.tvBankInfo.setBackgroundResource(R.drawable.project_unselected_btn_bg)
        binding.tvPersonalInfo.setTextColor(ContextCompat.getColor(this, R.color.white))
        binding.tvBankInfo.setTextColor(ContextCompat.getColor(this, R.color.project_color))

    }

    override fun initViews() {
        model = ViewModelProvider(this)[M1ViewModel::class.java]
        model.GetProfileApi(access_token = SharedPreferenceUtil.getInstance(this).accessToken)



    }

    override fun initControl() {
        binding.imgBack.setOnClickListener { finish() }
        binding.tvPersonalInfo.setOnClickListener {
            binding.cclPersonalInfo.isVisible=true
            binding.cclBankInfo.isVisible=false
            binding.tvPersonalInfo.setBackgroundResource(R.drawable.project_btn_bg)
            binding.tvBankInfo.setBackgroundResource(R.drawable.project_unselected_btn_bg)
            binding.tvPersonalInfo.setTextColor(ContextCompat.getColor(this, R.color.white))
            binding.tvBankInfo.setTextColor(ContextCompat.getColor(this, R.color.project_color))
        }
        binding.tvBankInfo.setOnClickListener {
            binding.cclPersonalInfo.isVisible=false
            binding.cclBankInfo.isVisible=true
            binding.tvBankInfo.setBackgroundResource(R.drawable.project_btn_bg)
            binding.tvPersonalInfo.setBackgroundResource(R.drawable.project_unselected_btn_bg)
            binding.tvPersonalInfo.setTextColor(ContextCompat.getColor(this, R.color.project_color))
            binding.tvBankInfo.setTextColor(ContextCompat.getColor(this, R.color.white))
        }
    }


    private fun observer() {
        model.getProfileResponse.observe(this)
        {
            val profileImage = it.data?.washerData?.profileImage
            if (!profileImage.isNullOrEmpty()) {
                Glide.with(this).load(profileImage).centerCrop()
                    .placeholder(R.drawable.profile_img_bg)
                    .into(binding.ivProfileImage)
                binding.tvShubhamSingh.text= it?.data.washerData.name
                binding.tvMobile.text= it?.data.washerData.mobileNumber
                binding.tvNoida.text= it?.data.washerData.address
                binding.tvHFGGDFG123.text= it?.data.washerData.bikeDetails?.modelName
                binding.tvVFHD1235.text= it?.data.washerData.bikeDetails?.plateNumber
                binding.tvBlack.text= it?.data.washerData.bikeDetails?.colour
                binding.tvSaudiNationalBank.text= it?.data.washerData.bankDetails?.name
                binding.tvJD948rjf94.text= it?.data.washerData.bankDetails?.code
                binding.tvAhmadUllah.text= it?.data.washerData.bankDetails?.accountHolderName
                binding.tv124854562475.text= it?.data.washerData.bankDetails?.accountNumber.toString()
                binding.tvSA038000006067519.text= it?.data.washerData.bankDetails?.accountNumber.toString()
            }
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

}