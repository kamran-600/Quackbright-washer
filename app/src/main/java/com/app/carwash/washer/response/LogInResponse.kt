package com.app.carwash.washer.response


import com.google.gson.annotations.SerializedName

data class LogInResponse(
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
        @SerializedName("washer_data")
        val washerData: WasherData?
    ) {
        data class WasherData(
            @SerializedName("access_token")
            val accessToken: String?,
            @SerializedName("address")
            val address: String?,
            @SerializedName("address_ar")
            val addressAr: String?,
            @SerializedName("address_urdu")
            val addressUrdu: String?,
            @SerializedName("bank_details")
            val bankDetails: BankDetails?,
            @SerializedName("bike_details")
            val bikeDetails: BikeDetails?,
            @SerializedName("country_code")
            val countryCode: String?,
            @SerializedName("createdAt")
            val createdAt: String?,
            @SerializedName("device_token")
            val deviceToken: String?,
            @SerializedName("device_type")
            val deviceType: String?,
            @SerializedName("employment_type")
            val employmentType: String?,
            @SerializedName("employment_type_ar")
            val employmentTypeAr: String?,
            @SerializedName("employment_type_urdu")
            val employmentTypeUrdu: String?,
            @SerializedName("_id")
            val id: String?,
            @SerializedName("is_otp_verified")
            val isOtpVerified: Boolean?,
            @SerializedName("is_profile_created")
            val isProfileCreated: Boolean?,
            @SerializedName("language")
            val language: Int?,
            @SerializedName("last_login")
            val lastLogin: Long?,
            @SerializedName("latitude")
            val latitude: Double?,
            @SerializedName("location")
            val location: List<Location?>?,
            @SerializedName("longitude")
            val longitude: Double?,
            @SerializedName("mobile_number")
            val mobileNumber: String?,
            @SerializedName("name")
            val name: String?,
            @SerializedName("name_ar")
            val nameAr: String?,
            @SerializedName("name_urdu")
            val nameUrdu: String?,
            @SerializedName("otp")
            val otp: String?,
            @SerializedName("otp_exp")
            val otpExp: Int?,
            @SerializedName("password")
            val password: String?,
            @SerializedName("profile_image")
            val profileImage: String?,
            @SerializedName("status")
            val status: Int?,
            @SerializedName("updatedAt")
            val updatedAt: String?,
            @SerializedName("washer_status")
            val washerStatus: Int?,
            @SerializedName("washer_status_time")
            val washerStatusTime: Long?
        ) {
            data class BankDetails(
                @SerializedName("account_holder_name")
                val accountHolderName: String?,
                @SerializedName("account_holder_name_ar")
                val accountHolderNameAr: String?,
                @SerializedName("account_holder_name_urdu")
                val accountHolderNameUrdu: String?,
                @SerializedName("account_number")
                val accountNumber: Long?,
                @SerializedName("code")
                val code: String?,
                @SerializedName("iban_number")
                val ibanNumber: String?,
                @SerializedName("name")
                val name: String?,
                @SerializedName("name_ar")
                val nameAr: String?,
                @SerializedName("name_urdu")
                val nameUrdu: String?
            )

            data class BikeDetails(
                @SerializedName("colour")
                val colour: String?,
                @SerializedName("colour_ar")
                val colourAr: String?,
                @SerializedName("colour_urdu")
                val colourUrdu: String?,
                @SerializedName("model_name")
                val modelName: String?,
                @SerializedName("model_name_ar")
                val modelNameAr: String?,
                @SerializedName("model_name_urdu")
                val modelNameUrdu: String?,
                @SerializedName("plate_number")
                val plateNumber: String?
            )

            data class Location(
                @SerializedName("city")
                val city: String?,
                @SerializedName("_id")
                val id: String?,
                @SerializedName("latitude")
                val latitude: Double?,
                @SerializedName("longitude")
                val longitude: Double?,
                @SerializedName("status")
                val status: Int?,
                @SerializedName("zip_code")
                val zipCode: String?
            )
        }
    }
}