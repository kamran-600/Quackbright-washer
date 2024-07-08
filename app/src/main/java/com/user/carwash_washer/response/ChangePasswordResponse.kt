package com.user.carwash_washer.response


import com.google.gson.annotations.SerializedName

data class ChangePasswordResponse(
    @SerializedName("data")
    val `data`: Data?,
    @SerializedName("message")
    val message: String?,
    @SerializedName("status")
    val status: Int?,
    @SerializedName("success")
    val success: Boolean?
) {
    class Data
}