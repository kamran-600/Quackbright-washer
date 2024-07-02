package com.user.carwash_washer.base

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.user.carwash_washer.webservice.ApiInterface
import com.user.carwash_washer.webservice.Retrofit


abstract class BaseViewModel : ViewModel() {
    val throwable = MutableLiveData<Throwable?>()
    val success = MutableLiveData<Any>()

    val api : ApiInterface by lazy {
        Retrofit.createBaseApiService()
    }

    fun onResponseError(it: Throwable?) {
        throwable.postValue(it)
    }

}