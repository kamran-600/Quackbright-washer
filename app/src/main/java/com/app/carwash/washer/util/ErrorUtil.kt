package com.app.carwash.washer.util

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast
import com.app.carwash.washer.been.ErrorBean
import com.app.carwash.washer.ui.login.LoginActivity
import com.app.carwash.washer.util.GsonUtil.getGsonInstance
import retrofit2.HttpException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

object ErrorUtil {
    val TAG = ErrorUtil::class.simpleName

    fun handlerGeneralError(context: Context?, throwable: Throwable) {
        Log.e(TAG, "Error: ${throwable.message}")
        throwable.printStackTrace()

        if (context == null) return

        when (throwable) {
            //For Display Toast

            is ConnectException -> Toast.makeText(
                    context,
                    "Network Error PLease Try Later ",
                    Toast.LENGTH_SHORT
            ).show()
            is SocketTimeoutException -> Toast.makeText(
                    context,
                    "Connection Lost PLease Try Later",
                    Toast.LENGTH_SHORT
            ).show()
            is UnknownHostException, is InternalError -> Toast.makeText(
                    context,
                    "Server Error PLease Try Later",
                    Toast.LENGTH_SHORT
            ).show()

            is HttpException -> {
                try {
                    when (throwable.code()) {
                      401   -> {
                            //Logout
                            displayError(context,throwable)

/*
                          Toast.makeText(
                              context, "token has been expired",
                              Toast.LENGTH_LONG
                          ).show()
*/
                        }

                        else -> {
                            displayError(context, throwable)
                        }
                    }
                } catch (exception: Exception) {
                    Log.e("error", exception.toString())
                }
            }
            else -> {
                Toast.makeText(
                        context, "something_went_wrong",
                        Toast.LENGTH_LONG
                ).show()
            }

        }
    }


    fun displayError(context: Context, exception: HttpException) {
        Log.i(TAG, "displayError()")
        try {
            val errorBody = getGsonInstance().fromJson(
                    exception.response()!!.errorBody()?.charStream(),
                    ErrorBean::class.java
            )
            if (errorBody.message.contains("jwt expired") && context !is LoginActivity){
                    context.startActivity(Intent(context, LoginActivity::class.java))
                    ( context as Activity).finishAffinity()
            }
            Toast.makeText(context, errorBody.message, Toast.LENGTH_SHORT).show()

        } catch (e: Exception) {
            Log.e("MyExceptions", e.message!!)
            Toast.makeText(
                    context, "error_exception",
                    Toast.LENGTH_SHORT
            ).show()
        }
    }
}

