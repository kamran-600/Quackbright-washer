package com.app.carwash.washer.base

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.app.carwash.washer.webservice.ApiInterface
import com.app.carwash.washer.webservice.Retrofit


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