package com.app.carwash.washer.webservice

import com.app.carwash.washer.response.ChangePasswordResponse
import com.app.carwash.washer.response.ForgetPasswordResponse
import com.app.carwash.washer.response.GetProfileResponse
import com.app.carwash.washer.response.LogInResponse
import com.app.carwash.washer.response.UpdateStatusResponse
import com.app.carwash.washer.response.Verifyotpresponse
import com.app.carwash.washer.util.AppConstant
import io.reactivex.Observable
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST


interface ApiInterface {
    @FormUrlEncoded
    @POST(AppConstant.Login)
    fun Login(
        @Field("language") language: Int,
        @Field("country_code") country_code: String,
        @Field("mobile_number") mobile_number: String,
        @Field("password") password: String,
        @Field("device_type") device_type: String,
        @Field("device_token") device_token: String,
        @Field("latitude") latitude: String,
        @Field("longitude") longitude: String,
    ): Observable<LogInResponse>

    @FormUrlEncoded
    @POST(AppConstant.ForgetPassword)
    fun ForgetPassword(
        @Field("mobile_number") mobile_number: String,
        @Field("country_code") country_code: String,
    ): Observable<ForgetPasswordResponse>

    @FormUrlEncoded
    @POST(AppConstant.VerifyOtp)
    fun VerifyOtp(
        @Header("access_token") access_token: String,
        @Field("otp") otp: String,
    ): Observable<Verifyotpresponse>

    @FormUrlEncoded
    @POST(AppConstant.ChangePassword)
    fun ChangePassword(
        @Header("access_token") access_token: String,
        @Field("new_password") new_password: String,
        @Field("confirm_new_password") confirm_new_password: String,
    ): Observable<ChangePasswordResponse>

    @GET(AppConstant.GetProfile)
    fun GetProfile(
        @Header("access_token") access_token: String,
    ): Observable<GetProfileResponse>

    @FormUrlEncoded
    @POST(AppConstant.UpdateStatus)
    fun UpdateStatus(
        @Header("access_token") access_token: String,
        @Field("washer_status") washer_status: Int,
        @Field("washer_status_time") washer_status_time: Long,
    ): Observable<UpdateStatusResponse>


    @GET(AppConstant.bookingUpcomingList)
    fun bookingUpcomingList(
        @Header("access_token") access_token: String,
    ): Observable<GetProfileResponse>


    @GET(AppConstant.bookingOngoingList)
    fun bookingOngoingList(
        @Header("access_token") access_token: String,
    ): Observable<GetProfileResponse>


    @GET(AppConstant.bookingPastList)
    fun bookingPastList(
        @Header("access_token") access_token: String,
    ): Observable<GetProfileResponse>


    @GET(AppConstant.bookingUpdateStatus)
    fun bookingUpdateStatus(
        @Header("access_token") access_token: String,
    ): Observable<GetProfileResponse>

    @GET(AppConstant.bookingCancel)
    fun bookingCancel(
        @Header("access_token") access_token: String,
    ): Observable<GetProfileResponse>

    @GET(AppConstant.updateVehicleStatus)
    fun updateVehicleStatus(
        @Header("access_token") access_token: String,
    ): Observable<GetProfileResponse>

    @GET(AppConstant.uploadImage)
    fun uploadImage(
        @Header("access_token") access_token: String,
    ): Observable<GetProfileResponse>


    @GET(AppConstant.bookingDetail)
    fun bookingDetail(
        @Header("access_token") access_token: String,
    ): Observable<GetProfileResponse>

    @GET(AppConstant.bookingMarkAsComplete)
    fun bookingMarkAsComplete(
        @Header("access_token") access_token: String,
    ): Observable<GetProfileResponse>


}


/* @FormUrlEncoded
@POST(AppConstant.Signup)
fun Signup(
 @Field("full_name") full_name: String,
 @Field("country_code") country_code: String,
 @Field("mobile_number") mobile_number: String,
 @Field("password") password: String,
 @Field("confirm_password") confirm_password: String,
 @Field("is_terms") is_terms: String,
 @Field("device_type") device_type: String,
 @Field("device_token") device_token: String,
): Observable<SignupResponse>

}*/
/*  @GET("autocomplete/json")
fun getLocation(
  @Query("key") key: String,
  @Query("input") input: String
): Observable<SearchLocationResponse>

@GET("details/json")
fun getPlaceDetails(
  @Query("key") key: String,
  @Query("placeid") placeid: String
): Observable<PlaceDetailsResponse>

@FormUrlEncoded
@POST(AppConstant.LoginSignup)
fun LoginSignup(
  @Field("countryCode") countryCode: String,
  @Field("mobileNumber") mobileNumber: String,
  @Field("deviceToken") deviceToken: String,
  @Field("deviceType") deviceType: Int,
  @Field("latitude") latitude: Double,
  @Field("longitude") longitude: Double,
): Observable<LoginResponse>

@PATCH(AppConstant.LoginSignup)
fun profileRegistter(
  @Header("accesstoken") accessToken: String,
  @Body request: ProfileRegisterRequest
): Observable<ProfileCompletionResponse>

@FormUrlEncoded
@POST(AppConstant.OtpVerifyResendOtp)
fun OtpVerifyResendOtp(
  @Header("accesstoken") accesstoken: String,
  @Field("otp") otp: String,
): Observable<OtpVerifyResponse>

@GET(AppConstant.OtpVerifyResendOtp)
fun resend_otp(
  @Header("accesstoken") accesstoken: String
): Observable<LoginResponse>

@FormUrlEncoded
@POST(AppConstant.city)
fun city(
  @Field("countryCode") countryCode: String
): Observable<CityResponse>

@GET(AppConstant.get_profile)
fun get_profile(
  @Header("accesstoken") accesstoken: String
): Observable<GetProfileResponse>

@GET(AppConstant.logout)
fun logout(
  @Header("accesstoken") accesstoken: String
): Observable<LogoutResponse>


@PUT(AppConstant.edit_profile)
fun edit_profile(
  @Header("accesstoken") accesstoken: String,
  @Body request: EditProfileRequest
): Observable<EditProfileResponse>

@GET(AppConstant.address_list)
fun address_list(
  @Header("accesstoken") accesstoken: String
): Observable<GetAddressListResponse>

@DELETE(AppConstant.delete_address)
fun delete_address(
  @Header("accesstoken") accesstoken: String,
  @Path("id") id: String
): Observable<DeleteAddressResponse>

@Multipart
@POST(AppConstant.file_upload)
fun file_upload(
  @Part() upload_user_file: MultipartBody.Part?
): Observable<FileUploadResponse>

@FormUrlEncoded
@POST(AppConstant.getLoadBoxVehicleTypeListForLoad)
fun getLoadBoxVehicleTypeListForLoad(
  @Field("countryCode") countryCode: String,
  @Field("type") type: String
): Observable<GetLoadBoxVehicleTypeListForLoad_Response>

@FormUrlEncoded
@POST(AppConstant.add_address)
fun add_address(
  @Header("accesstoken") accesstoken: String,
  @Field("lat") lat: Double,
  @Field("long") long: Double,
  @Field("fullAddress") fullAddress: String,
  @Field("apartment") apartment: String,
  @Field("flatNumber") flatNumber: String,
  @Field("landmark") landmark: String,
  @Field("locationType") locationType: String,
  @Field("otherLocationType") otherLocationType: String,
): Observable<AddAndEditAddressResponse>

@FormUrlEncoded
@PUT(AppConstant.edit_address)
fun edit_address(
  @Header("accesstoken") accesstoken: String,
  @Path("id") id: String,
  @Field("lat") lat: Double,
  @Field("long") long: Double,
  @Field("fullAddress") fullAddress: String,
  @Field("apartment") apartment: String,
  @Field("flatNumber") flatNumber: String,
  @Field("landmark") landmark: String,
  @Field("locationType") locationType: String,
  @Field("otherLocationType") otherLocationType: String,
): Observable<AddAndEditAddressResponse>


@GET(AppConstant.walletHistory)
fun walletHistory(
  @Header("accesstoken") accesstoken: String
): Observable<WalletHistoryResponse>

@FormUrlEncoded
@POST(AppConstant.addMoneyInWalletWallet)
fun addMoneyInWallet(
  @Header("accesstoken") accesstoken: String,
  @Field("amount") amount: String
): Observable<AddWalletResponse>

@FormUrlEncoded
@POST(AppConstant.promoCodeList)
fun promoCodeList(
  @Header("accesstoken") accesstoken: String,
  @Path("country") country: String,
  @Field("serviceType") serviceType: String
): Observable<PromoCodeListResponse>

@POST(AppConstant.checkoutServiceforLoad)
fun checkoutServiceforLoad(
  @Header("accesstoken") accesstoken: String,
  @Body request: CheckoutServiceforLoadRequest
): Observable<CheckoutServiceforLoadResponse>

@POST(AppConstant.checkoutServiceforLoad)
fun checkoutServiceforCARLIFT(
  @Header("accesstoken") accesstoken: String,
  @Body request: CheckoutServiceforCARLIFTRequest
): Observable<CheckoutServiceforLoadResponse>

@POST(AppConstant.checkoutServiceforLoad)
fun checkoutServiceforTanker(
  @Header("accesstoken") accesstoken: String,
  @Body request: CheckoutServiceforTankerRequest
): Observable<CheckoutServiceforLoadResponse>

@FormUrlEncoded
@POST(AppConstant.applyPromoCode)
fun applyPromoCode(
  @Field("promoCode") promoCode: String,
  @Field("serviceType") serviceType: String,
): Observable<ApplyPromocodeResponse>

@POST(AppConstant.placeOrder)
fun placeOrder(
  @Header("accesstoken") accesstoken: String,
  @Body request: PlaceOrderRequest
): Observable<PlaceOrderResponse>

@GET(AppConstant.upcoming)
fun upcoming(
  @Header("accesstoken") accesstoken: String
): Observable<OngoingOrderListResponse>

@GET(AppConstant.ongoing)
fun ongoing(
  @Header("accesstoken") accesstoken: String
): Observable<OngoingOrderListResponse>

@GET(AppConstant.past)
fun past(
  @Header("accesstoken") accesstoken: String
): Observable<OngoingOrderListResponse>

@FormUrlEncoded
@POST(AppConstant.cancelOrder)
fun cancelOrder(
  @Header("accesstoken") accesstoken: String,
  @Field("orderId") orderId: String,
  @Field("reason") reason: String,
): Observable<CancelOrderResponse>

@POST(AppConstant.payment)
fun payment(
  @Header("accesstoken") accesstoken: String,
  @Body request: PayPaymentRequest
): Observable<PaymentResponse>
}




*/