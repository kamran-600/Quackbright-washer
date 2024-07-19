package com.user.carwash_washer.ui.home

import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.CountDownTimer
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.core.widget.ImageViewCompat
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.user.carwash_washer.R
import com.user.carwash_washer.ViewModel.M1ViewModel
import com.user.carwash_washer.databinding.FragmentBookingBinding
import com.user.carwash_washer.util.ErrorUtil
import com.user.carwash_washer.util.ProgressDialogUtils
import com.user.carwash_washer.util.SharedPreferenceUtil

class BookingFragment : Fragment() {
    lateinit var binding: FragmentBookingBinding
    lateinit var model: M1ViewModel
    private var countDownTimer: CountDownTimer? = null
    private var timerRunning = false
    private var elapsedTime = 0L // Track elapsed time
    var washer_status_time: Long = 0
    var washerStatus: Int = 0


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentBookingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
        initControl()
        observer()

    }

    override fun onResume() {
        super.onResume()
        model.GetProfileApi(access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken)

    }

    private fun initView() {
        model = ViewModelProvider(this)[M1ViewModel::class.java]


    }

    private fun initControl() {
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

            if (SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus != 1) {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
                    washer_status = 1,
                    washer_status_time = currentTimeMillis
                )

            }
        }
        binding.tvBreakStatus.setOnClickListener {
            binding.cclSelectWasherStatus.isVisible = false
            if (SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus != 2) {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
                    washer_status = 2,
                    washer_status_time = currentTimeMillis
                )

            }

        }

        binding.tvBusy.setOnClickListener {
            binding.cclSelectWasherStatus.isVisible = false
            if (SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus != 3) {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
                    washer_status = 3,
                    washer_status_time = currentTimeMillis

                )

            }

        }
        binding.tvOflineStatus.setOnClickListener {
            binding.cclSelectWasherStatus.isVisible = false
            if (SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus != 4) {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
                    washer_status = 4,
                    washer_status_time = currentTimeMillis

                )

            }

        }

    }

    private fun observer() {
        model.updateStatusResponse.observe(viewLifecycleOwner)
        {
            // showToastF(it.message)
            SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus =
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
        model.getProfileResponse.observe(viewLifecycleOwner)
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
            SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus =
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
        model.progress.observe(viewLifecycleOwner) {
            if (it) {
                ProgressDialogUtils.getInstance().hideProgress()
                ProgressDialogUtils.getInstance().showProgress(requireContext(), false)
            } else {
                ProgressDialogUtils.getInstance().hideProgress()
            }
        }
        model.error.observe(viewLifecycleOwner) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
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
                            access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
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