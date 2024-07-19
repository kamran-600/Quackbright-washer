package com.user.carwash_washer.ViewModel

import androidx.lifecycle.MutableLiveData
import com.user.carwash_washer.base.BaseViewModel
import com.user.carwash_washer.response.ChangePasswordResponse
import com.user.carwash_washer.response.ForgetPasswordResponse
import com.user.carwash_washer.response.GetProfileResponse
import com.user.carwash_washer.response.LogInResponse
import com.user.carwash_washer.response.UpdateStatusResponse
import com.user.carwash_washer.response.Verifyotpresponse
import io.reactivex.disposables.Disposable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers


class M1ViewModel : BaseViewModel() {
    lateinit var disposable: Disposable
    var error = MutableLiveData<Throwable>()
    var progress = MutableLiveData<Boolean>()


    val logInResponse = MutableLiveData<LogInResponse>()
    fun LoginHitApi(
        language: Int, country_code: String,
        mobile_number: String, device_type: String,  password: String,
        device_token: String, latitude: String, longitude: String,
    ) {
        disposable = api.Login(
            language,
            country_code,
            mobile_number,
            password,
            device_type,
            device_token,
            latitude,
            longitude

        )
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe({
                logInResponse.value = it
            },
                {
                    error.value = it
                })
    }


    val forgetPasswordResponse = MutableLiveData<ForgetPasswordResponse>()
    fun ForgetPassApi(
        mobile_number: String, country_code: String,
    ) {
        disposable = api.ForgetPassword(
            mobile_number, country_code


        )
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe({
                forgetPasswordResponse.value = it
            },
                {
                    error.value = it
                })
    }


    val verifyotpresponse = MutableLiveData<Verifyotpresponse>()
    fun VerifyOtpApi(
        access_token: String, otp: String,
    ) {
        disposable = api.VerifyOtp(
            access_token, otp
        )
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe({
                verifyotpresponse.value = it
            },
                {
                    error.value = it
                })
    }

    val changePasswordResponse = MutableLiveData<ChangePasswordResponse>()
    fun ChangePasswordApi(
        access_token: String, new_password: String, confirm_new_password: String,
    ) {
        disposable = api.ChangePassword(
            access_token, new_password, confirm_new_password

        )
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe({
                changePasswordResponse.value = it
            },
                {
                    error.value = it
                })
    }

    val getProfileResponse = MutableLiveData<GetProfileResponse>()
    fun GetProfileApi(
        access_token: String,
    ) {
        disposable = api.GetProfile(
            access_token

        )
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe({
                getProfileResponse.value = it
            },
                {
                    error.value = it
                })
    }
 val updateStatusResponse = MutableLiveData<UpdateStatusResponse>()
    fun UpdateStatusApi(
        access_token: String,washer_status:Int,washer_status_time:Long
    ) {
        disposable = api.UpdateStatus(
            access_token , washer_status, washer_status_time
        )
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe({
                updateStatusResponse.value = it
            },
                {
                    error.value = it
                })
    }


}