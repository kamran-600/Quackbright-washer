package com.app.carwash.washer.ui.home

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.carwash.washer.R
import com.app.carwash.washer.adapter.AdditionaItemAdapter
import com.app.carwash.washer.adapter.VehicleToWashAdapter
import com.app.carwash.washer.base.BaseActivity
import com.app.carwash.washer.databinding.ActivityBookingDetailBinding
import com.app.carwash.washer.databinding.FragmentBottomSheetBinding
import com.app.carwash.washer.util.ErrorUtil.TAG
import com.app.carwash.washer.util.moveActivity
import com.app.carwash.washer.util.statusBarTransparentWithBlackIcons

class BookingDetailActivity : BaseActivity() {
    private lateinit var binding: ActivityBookingDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookingDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        statusBarTransparentWithBlackIcons()

        val pageNo = intent.getIntExtra("page_no", 0)
        if (pageNo == 703) {
            binding.ConstUpdateStatus.visibility = View.VISIBLE
            binding.ConstBtns.visibility = View.GONE

        } else {
            binding.ConstBtns.visibility = View.VISIBLE
            binding.ConstUpdateStatus.visibility = View.GONE

        }
        initViews()
        initControl()

    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.ivBack.setOnClickListener { finish() }
        binding.btnCancel.setOnClickListener { openBottomSheet() }
        binding.btnGoClean.setOnClickListener { moveActivity(HomeActivity()) }

        binding.rvAdditionalItems.adapter = AdditionaItemAdapter()
        binding.rvVehiclesWash.adapter = VehicleToWashAdapter()


    }

    private fun openBottomSheet() {
        val bottomSheetFragment = BottomSheetFragment()
        bottomSheetFragment.show(
            this.supportFragmentManager,
            bottomSheetFragment.tag
        )
    }
}