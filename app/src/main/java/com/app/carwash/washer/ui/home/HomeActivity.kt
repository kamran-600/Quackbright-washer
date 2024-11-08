package com.app.carwash.washer.ui.home

import android.annotation.SuppressLint
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.CountDownTimer
import androidx.core.view.isVisible
import androidx.core.widget.ImageViewCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.app.carwash.washer.R
import com.app.carwash.washer.ViewModel.M1ViewModel
import com.app.carwash.washer.databinding.ActivityHomeBinding
import com.app.carwash.washer.base.BaseActivity
import com.app.carwash.washer.ui.home.earning_fragment.EarningsFragment
import com.app.carwash.washer.util.ErrorUtil
import com.app.carwash.washer.util.ProgressDialogUtils
import com.app.carwash.washer.util.SharedPreferenceUtil
import com.app.carwash.washer.util.statusBarTransparentWithBlackIcons
import com.bumptech.glide.Glide

class HomeActivity : BaseActivity() {
    lateinit var binding: ActivityHomeBinding
    lateinit var model: M1ViewModel
    private var countDownTimer: CountDownTimer? = null
    private var timerRunning = false
    private var elapsedTime = 0L // Track elapsed time
    var washer_status_time: Long = 0
    var washerStatus: Int = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        observer()

        binding.bottomNavigationView.itemIconTintList = null
        replaceFragment(BookingFragment())
        SharedPreferenceUtil.getInstance(this).isUserLogin = 2
        statusBarTransparentWithBlackIcons()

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


    override fun onResume() {
        super.onResume()
        model.GetProfileApi(access_token = SharedPreferenceUtil.getInstance(this).accessToken)

    }

    override fun initViews() {
        model = ViewModelProvider(this)[M1ViewModel::class.java]


    }

    override fun initControl() {


        binding.bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.menu_booking -> {

                    binding.apply {
                        topProfileView.isVisible = true
                        imgBell.isVisible = true
                        imgProfile.isVisible = true
                        tvName.isVisible = true
                        tvAvailable.isVisible = true
                        tvTimer.isVisible = true
                    }

                    replaceFragment(BookingFragment())

                }

                R.id.menu_earning -> {

                    binding.apply {
                        topProfileView.isVisible = true
                        imgBell.isVisible = true
                        imgProfile.isVisible = true
                        tvName.isVisible = true
                        tvAvailable.isVisible = true
                        tvTimer.isVisible = true
                    }

                    replaceFragment(EarningsFragment())
                }

                R.id.menu_profile -> {

                    binding.apply {
                        topProfileView.isVisible = false
                        imgBell.isVisible = false
                        imgProfile.isVisible = false
                        tvName.isVisible = false
                        tvAvailable.isVisible = false
                        cclSelectWasherStatus.isVisible = false
                        tvTimer.isVisible = false
                    }

                    replaceFragment(ProfileFragment())


                }

            }
            true
        }


        val currentTimeMillis = System.currentTimeMillis()
        binding.tvAvailable.setOnClickListener {
            if (!binding.cclSelectWasherStatus.isVisible) {
                binding.cclSelectWasherStatus.isVisible = true
            } else {
                binding.cclSelectWasherStatus.isVisible = false
            }

        }
        binding.tvAvailableStatus.setOnClickListener {
            binding.cclSelectWasherStatus.isVisible = false

            if (SharedPreferenceUtil.getInstance(this@HomeActivity).isSelectedStatus != 1) {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(this@HomeActivity).accessToken,
                    washer_status = 1,
                    washer_status_time = currentTimeMillis
                )

            }
        }
        binding.tvBreakStatus.setOnClickListener {
            binding.cclSelectWasherStatus.isVisible = false
            if (SharedPreferenceUtil.getInstance(this@HomeActivity).isSelectedStatus != 2) {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(this@HomeActivity).accessToken,
                    washer_status = 2,
                    washer_status_time = currentTimeMillis
                )

            }

        }

        binding.tvBusy.setOnClickListener {
            binding.cclSelectWasherStatus.isVisible = false
            if (SharedPreferenceUtil.getInstance(this@HomeActivity).isSelectedStatus != 3) {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(this@HomeActivity).accessToken,
                    washer_status = 3,
                    washer_status_time = currentTimeMillis

                )

            }

        }
        binding.tvOflineStatus.setOnClickListener {
            binding.cclSelectWasherStatus.isVisible = false
            if (SharedPreferenceUtil.getInstance(this@HomeActivity).isSelectedStatus != 4) {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(this@HomeActivity).accessToken,
                    washer_status = 4,
                    washer_status_time = currentTimeMillis

                )

            }

        }

    }

    private fun observer() {
        model.updateStatusResponse.observe(this)
        {
            // showToastF(it.message)
            SharedPreferenceUtil.getInstance(this).isSelectedStatus =
                it?.data?.washerData?.washerStatus
            when (it.data?.washerData?.washerStatus) {
                1 -> {
                    binding.tvAvailable.text = "Available"
                    startTimer(0)
                    val colorTint = ColorStateList.valueOf(Color.parseColor("#4CAF50"))
                    ImageViewCompat.setImageTintList(binding.imgDot, colorTint)
                    binding.tvTimer.setTextColor(Color.parseColor("#4CAF50"))

                    val drawable = binding.tvTimer.background as GradientDrawable
                    drawable.setStroke(
                        2,
                        Color.parseColor("#4CAF50")
                    ) // Change stroke color to orange
                    binding.tvTimer.background = drawable
                }

                2 -> {
                    binding.tvAvailable.text = "Break"
                    startTimer(0)
                    val colorTint = ColorStateList.valueOf(Color.parseColor("#FF9C22"))
                    ImageViewCompat.setImageTintList(binding.imgDot, colorTint)
                    binding.tvTimer.setTextColor(Color.parseColor("#FF9C22"))

                    val drawable = binding.tvTimer.background as GradientDrawable
                    drawable.setStroke(
                        2,
                        Color.parseColor("#FF9C22")
                    ) // Change stroke color to orange
                    binding.tvTimer.background = drawable


                }

                3 -> {
                    binding.tvAvailable.text = "Busy"
                    startTimer(0)
                    val colorTint = ColorStateList.valueOf(Color.parseColor("#E6131A"))
                    ImageViewCompat.setImageTintList(binding.imgDot, colorTint)
                    binding.tvTimer.setTextColor(Color.parseColor("#E6131A"))

                    val drawable = binding.tvTimer.background as GradientDrawable
                    drawable.setStroke(
                        2,
                        Color.parseColor("#E6131A")
                    ) // Change stroke color to orange
                    binding.tvTimer.background = drawable


                }

                4 -> {
                    binding.tvAvailable.text = "Offline"
                    startTimer(0)
                    val colorTint = ColorStateList.valueOf(Color.parseColor("#C9CAC9"))
                    ImageViewCompat.setImageTintList(binding.imgDot, colorTint)
                    binding.tvTimer.setTextColor(Color.parseColor("#C9CAC9"))

                    val drawable = binding.tvTimer.background as GradientDrawable
                    drawable.setStroke(
                        2,
                        Color.parseColor("#C9CAC9")
                    ) // Change stroke color to orange
                    binding.tvTimer.background = drawable


                    /* countDownTimer?.cancel()
                     timerRunning = false // Mark timer as not running
                     binding.tvTimer.text="00:00:00"*/
                }
            }

        }
        model.getProfileResponse.observe(this)
        {
            washer_status_time = it?.data?.washerData?.washerStatusTime!!
            washerStatus = it?.data?.washerData?.washerStatus!!
            val profileImage = it.data?.washerData?.profileImage
            if (!profileImage.isNullOrEmpty()) {
                Glide.with(this).load(profileImage).centerCrop()
                    .placeholder(R.drawable.profile_img_bg)
                    .into(binding.imgProfile)
                binding.tvName.text = it?.data.washerData.name
            }
            SharedPreferenceUtil.getInstance(this@HomeActivity).isSelectedStatus =
                it?.data?.washerData?.washerStatus

            when (washerStatus) {
                1 -> {
                    binding.tvAvailable.text = "Available"
                    val elapsedTime = calculateElapsedTime()
                    startTimer(elapsedTime)
                    val colorTint = ColorStateList.valueOf(Color.parseColor("#4CAF50"))
                    ImageViewCompat.setImageTintList(binding.imgDot, colorTint)
                    binding.tvTimer.setTextColor(Color.parseColor("#4CAF50"))

                    val drawable = binding.tvTimer.background as GradientDrawable
                    drawable.setStroke(
                        2,
                        Color.parseColor("#4CAF50")
                    ) // Change stroke color to orange
                    binding.tvTimer.background = drawable

                }

                2 -> {
                    binding.tvAvailable.text = "Break"
                    val elapsedTime = calculateElapsedTime()
                    startTimer(elapsedTime)
                    val colorTint = ColorStateList.valueOf(Color.parseColor("#FF9C22"))
                    ImageViewCompat.setImageTintList(binding.imgDot, colorTint)
                    binding.tvTimer.setTextColor(Color.parseColor("#FF9C22"))

                    val drawable = binding.tvTimer.background as GradientDrawable
                    drawable.setStroke(
                        2,
                        Color.parseColor("#FF9C22")
                    ) // Change stroke color to orange
                    binding.tvTimer.background = drawable

                }

                3 -> {
                    binding.tvAvailable.text = "Busy"
                    val elapsedTime = calculateElapsedTime()
                    startTimer(elapsedTime)
                    val colorTint = ColorStateList.valueOf(Color.parseColor("#E6131A"))
                    ImageViewCompat.setImageTintList(binding.imgDot, colorTint)
                    binding.tvTimer.setTextColor(Color.parseColor("#E6131A"))

                    val drawable = binding.tvTimer.background as GradientDrawable
                    drawable.setStroke(
                        2,
                        Color.parseColor("#E6131A")
                    ) // Change stroke color to orange
                    binding.tvTimer.background = drawable

                }

                4 -> {
                    binding.tvAvailable.text = "Offline"
                    val elapsedTime = calculateElapsedTime()
                    startTimer(elapsedTime)
                    val colorTint = ColorStateList.valueOf(Color.parseColor("#C9CAC9"))
                    ImageViewCompat.setImageTintList(binding.imgDot, colorTint)
                    binding.tvTimer.setTextColor(Color.parseColor("#C9CAC9"))

                    val drawable = binding.tvTimer.background as GradientDrawable
                    drawable.setStroke(
                        2,
                        Color.parseColor("#C9CAC9")
                    ) // Change stroke color to orange
                    binding.tvTimer.background = drawable


                }
            }


        }


        model.progress.observe(this@HomeActivity) {
            if (it) {
                ProgressDialogUtils.getInstance().hideProgress()
                ProgressDialogUtils.getInstance().showProgress(this@HomeActivity, false)
            } else {
                ProgressDialogUtils.getInstance().hideProgress()
            }
        }
        model.error.observe(this@HomeActivity) {
            ErrorUtil.handlerGeneralError(this@HomeActivity, it)
        }

    }


    // Function to start the timer with initial elapsed time
    private fun startTimer(initialElapsedTime: Long) {
        val millisecondsIn24Hours = 24 * 60 * 60 * 1000
        countDownTimer?.cancel() // Cancel existing timer if any
        countDownTimer =
            object : CountDownTimer(millisecondsIn24Hours.toLong() - initialElapsedTime, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    val elapsedTime = millisecondsIn24Hours.toLong() - millisUntilFinished
                    updateTimerDisplay(elapsedTime)
                }

                override fun onFinish() {
                    // Handle timer finish if needed
                    if (washerStatus != 4) {
                        model.UpdateStatusApi(
                            access_token = SharedPreferenceUtil.getInstance(this@HomeActivity).accessToken,
                            washer_status = 4,
                            washer_status_time = System.currentTimeMillis()

                        )

                    }

                }
            }.start()

        /*        if (washerStatus != 4) {
                    countDownTimer?.start() // Start timer only if not offline
                    timerRunning = true // Mark timer as running
                } else {
                    updateTimerDisplay(0) // Display "00:00:00" immediately
                    timerRunning = false // Mark timer as not running
                }*/
        timerRunning = false // Mark timer as not running

    }


    private fun updateTimerDisplay(elapsedTime: Long) {
        val hours = (elapsedTime / 3600000).toInt()
        val minutes = ((elapsedTime % 3600000) / 60000).toInt()
        val seconds = ((elapsedTime % 60000) / 1000).toInt()
        binding.tvTimer.text = String.format("%02d:%02d:%02d", hours, minutes, seconds)
    }

    private fun calculateElapsedTime(): Long {
        val currentTimeMillis = System.currentTimeMillis()
        return currentTimeMillis - washer_status_time
    }
}