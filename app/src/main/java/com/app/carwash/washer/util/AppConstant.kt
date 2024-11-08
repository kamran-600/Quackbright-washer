package com.app.carwash.washer.util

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



    const val BASE_URL = "http://16.24.20.105:3000/api/v1/"


    const val Login = "car_washer/auth/login"
    const val ForgetPassword = "car_washer/auth/forget_password"
    const val VerifyOtp = "car_washer/auth/verify_otp"
    const val ChangePassword = "car_washer/auth/forget_change_password"
    const val GetProfile = "car_washer/profile"
    const val UpdateStatus = "car_washer/profile/update_status"
    const val bookingUpcomingList = "car_washer/booking/upcoming/list"
    const val bookingOngoingList = "car_washer/booking/ongoing/list"
    const val bookingPastList = "car_washer/booking/past/list"
    const val bookingUpdateStatus = "car_washer/booking/update_status"
    const val bookingCancel = "car_washer/booking/cancel"
    const val uploadImage = "car_washer/upload_image"
    const val updateVehicleStatus = "car_washer/booking/update_vehicle_status"
    const val bookingDetail = "car_washer/booking/detail"
    const val bookingMarkAsComplete = "car_washer/booking/mark_as_complete"







}