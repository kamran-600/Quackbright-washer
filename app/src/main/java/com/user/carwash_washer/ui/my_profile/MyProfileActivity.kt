package com.user.carwash_washer.ui.my_profile

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import com.user.carwash_washer.R
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivityMyProfileBinding
import com.user.carwash_washer.databinding.FragmentProfileBinding
import com.user.carwash_washer.util.statusBarTransparentWithBlackIcons

class MyProfileActivity : BaseActivity() {
    lateinit var binding: ActivityMyProfileBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityMyProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        statusBarTransparentWithBlackIcons()
        binding.cclPersonalInfo.isVisible=true
        binding.cclBankInfo.isVisible=false
        binding.tvPersonalInfo.setBackgroundResource(R.drawable.project_btn_bg)
        binding.tvBankInfo.setBackgroundResource(R.drawable.project_unselected_btn_bg)
        binding.tvPersonalInfo.setTextColor(ContextCompat.getColor(this, R.color.white))
        binding.tvBankInfo.setTextColor(ContextCompat.getColor(this, R.color.project_color))

    }

    override fun initViews() {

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
}