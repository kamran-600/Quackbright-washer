package com.user.carwash_washer.util

import android.app.Service
import android.content.Intent
import android.os.CountDownTimer
import android.os.IBinder


class TimerService(var timers:(String)->Unit): Service() {

    private var countDownTimer: CountDownTimer? = null
    override fun onCreate() {
        super.onCreate()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        var timeCount=""
        startTimer(){
            timeCount=it
        }
        timers(timeCount)
        return  START_STICKY
    }
    override fun onBind(intent: Intent?): IBinder? =null

    private fun startTimer(time:(String)->Unit) {
        // Calculate total milliseconds for 24 hours
        val millisecondsIn24Hours = 24 * 60 * 60 * 1000

        // countDownTimer?.cancel() // Cancel existing timer if any

        countDownTimer = object : CountDownTimer(millisecondsIn24Hours.toLong(), 1000) {
            var elapsedTime = 0L // Track elapsed time

            override fun onTick(millisUntilFinished: Long) {
                // Increment elapsed time by 1 second
                elapsedTime += 1000

                // Calculate hours, minutes, and seconds from elapsedTime
                val seconds = (elapsedTime / 1000 % 60).toInt()
                val minutes = (elapsedTime / (1000 * 60) % 60).toInt()
                val hours = (elapsedTime / (1000 * 60 * 60) % 24).toInt()

                // Format the time string and set it to tvTimer
                val timeString = String.format("%02d:%02d:%02d", hours, minutes, seconds)
                time(timeString)
              //  binding.tvTimer.text = timeString

            }

            override fun onFinish() {
                // Handle timer finish if needed
            }
        }.start() // Start the timer
   //     timerRunning = true // Mark timer as running
    }

}