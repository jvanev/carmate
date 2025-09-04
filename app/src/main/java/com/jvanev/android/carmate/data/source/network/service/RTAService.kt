package com.jvanev.android.carmate.data.source.network.service

import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.Random

interface RTAService {
    @GET("checkinsp.php")
    @Headers("Accept: image/jpeg")
    suspend fun fetchCaptchaImage(
        @Query("captcha/inspection") captchaInspection: Int = 1,
        @Query("rand") rand: Int = Random().nextInt(100),
    ): Response<ResponseBody>

    @POST("checkinsp.php")
    @FormUrlEncoded
    suspend fun checkInspection(
        @Field("regNum") regNum: String,
        @Field("captcha") captcha: String,
    ): Response<ResponseBody>
}
