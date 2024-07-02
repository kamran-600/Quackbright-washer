package com.user.carwash_washer.util

object AppConstant {

    const val PASSWORD_PATTERN =
        "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[\\\\\\/%§\"&“|`´}{°><:.;#')(@_\$\"!?*=^-]).{8,}\$"
    const val EMAIL_PATTERN =
        "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"

    const val GALLERY = 1111
    val IMAGE_MAX_SIZE = 1024
    const val VIDEO = 3333
    const val PDF = 1113
    const val CAMERA = 2222

    // Media Type
    const val MEDIA_TYPE_IMAGE = 1
    const val MEDIA_TYPE_VIDEO = 2

    const val PERSISTABLE_PREFRENCE_NAME = "social_media"

    val SEND: String = "send"
    val RESEND: String = "resend"

    const val REQUEST_CAMERA_IMAGE_CODE = 102
    const val REQUEST_GALLERY_eIMAGE_CODE = 103

    const val NUMBER_PATTERN = "^[0-9]*$"
    const val NAME_PATTERN = "[A-Za-z0-9]"

    // Intents Constants
    const val IS_MOBILE_VERIFIED = "is_mobile_verified"
    const val IS_FORGOT_PASSWORD = "is_forgot_password"
    const val EXTRA_COUNTRY_CODE = "country_code"
    const val EXTRA_MOBILE_NUMBER = "mobile_number"
    const val UP_DATE = "userupdate"
    const val SPLASH_TIME_OUT: Long = 3000



    const val BASE_URL = "http://18.61.198.76:3000"

    const val Signup = "api/v1/user/auth/user"
    const val OtpVerify = "api/v1/user/auth/user/otp"
    const val Login = "api/v1/user/auth/user/login"
    const val ResetOtp = "api/v1/user/auth/user/otp"







}