package com.user.carwash_washer.response


import com.google.gson.annotations.SerializedName

data class ForgetPasswordResponse(
    @SerializedName("data")
    val `data`: Data?,
    @SerializedName("message")
    val message: String?,
    @SerializedName("status")
    val status: Int?,
    @SerializedName("success")
    val success: Boolean?
) {
    data class Data(
        @SerializedName("access_token")
        val accessToken: String?,
        @SerializedName("country_code")
        val countryCode: String?,
        @SerializedName("mobile_number")
        val mobileNumber: String?
    )
}