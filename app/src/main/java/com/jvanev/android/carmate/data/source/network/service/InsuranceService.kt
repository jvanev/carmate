package com.jvanev.android.carmate.data.source.network.service

import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Query

interface InsuranceService {
    @GET("modules/capcha/securimage_show.php")
    @Headers("Accept: image/png")
    suspend fun fetchCaptchaImage(@Query("id") id: String): Response<ResponseBody>

    @POST("bg/информационен-център-и-справки/услуги/проверка-за-валидна-застраховка-грaждaнскa-отговорност-на-автомобилистите")
    @FormUrlEncoded
    suspend fun checkInsurance(
        @Field("date") date: String,
        @Field("datepickertime") datepickertime: String,
        @Field("captcha_code") captchaCode: String,
        @Field("captcha_id") captchaId: String,
        @Field("dkn") dkn: String = "",
        @Field("rama") rama: String = "",
        @Field("stiker") stiker: String = "",
        @Field("seria") seria: String = "",
        @Field("send") send: String = "търси",
    ): Response<ResponseBody>
}
