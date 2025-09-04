package com.jvanev.android.carmate.di

import android.annotation.SuppressLint
import android.net.TrafficStats
import com.jvanev.android.carmate.BuildConfig
import com.jvanev.android.carmate.data.source.network.SessionCookieJar
import com.jvanev.android.carmate.data.source.network.service.BgTollService
import com.jvanev.android.carmate.data.source.network.service.FineService
import com.jvanev.android.carmate.data.source.network.service.InsuranceService
import com.jvanev.android.carmate.data.source.network.service.RTAService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.security.SecureRandom
import java.security.cert.X509Certificate
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLSession
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager


@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {
    private val client = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .cookieJar(SessionCookieJar())
        .addInterceptor { chain ->
            val builder = chain.request()
                .newBuilder()

            if (chain.request().header("Accept") == null) {
                builder.addHeader("Accept", "application/json")
            }

            TrafficStats.setThreadStatsTag(0x666)
            chain.proceed(builder.build())
        }
        .build()

    /*
     * Due to some server misconfiguration, the server doesn't send all necessary
     * intermediate certificates, which causes the handshake to fail on some devices.
     * This client fixes the problem by disabling the certificate check - a very unsafe workaround.
     */
    private val unsafeClient = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .cookieJar(SessionCookieJar())
        .apply {
            try {
                @SuppressLint("CustomX509TrustManager")
                val trustManager = object : X509TrustManager {
                    @SuppressLint("TrustAllX509TrustManager")
                    override fun checkClientTrusted(
                        chain: Array<X509Certificate?>?,
                        authType: String?,
                    ) {
                    }

                    @SuppressLint("TrustAllX509TrustManager")
                    override fun checkServerTrusted(
                        chain: Array<X509Certificate?>?,
                        authType: String?,
                    ) {
                    }

                    override fun getAcceptedIssuers(): Array<X509Certificate?> {
                        return arrayOf()
                    }
                }
                val trustAllCerts: Array<TrustManager?> = arrayOf(trustManager)
                val sslContext = SSLContext.getInstance("SSL").apply {
                    init(null, trustAllCerts, SecureRandom())
                }
                val sslSocketFactory: SSLSocketFactory = sslContext.getSocketFactory()

                sslSocketFactory(sslSocketFactory, (trustAllCerts[0] as X509TrustManager?)!!)
                hostnameVerifier { hostname: String?, session: SSLSession? -> true }
            } catch (e: Exception) {
                throw RuntimeException(e)
            }
        }
        .build()

    @Provides
    @Singleton
    fun provideBgTollService(): BgTollService {
        val retrofit = Retrofit.Builder()
            .baseUrl(BuildConfig.VIGNETTE_API_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        return retrofit.create(BgTollService::class.java)
    }

    @Provides
    @Singleton
    fun provideFineService(): FineService {
        val retrofit = Retrofit.Builder()
            .baseUrl(BuildConfig.FINE_API_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        return retrofit.create(FineService::class.java)
    }

    @Provides
    @Singleton
    fun provideInsuranceService(): InsuranceService {
        val retrofit = Retrofit.Builder()
            .baseUrl(BuildConfig.INSURANCE_API_URL)
            .client(unsafeClient)
            .build()

        return retrofit.create(InsuranceService::class.java)
    }

    @Provides
    @Singleton
    fun provideRtaService(): RTAService {
        val retrofit = Retrofit.Builder()
            .baseUrl(BuildConfig.INSPECTION_API_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        return retrofit.create(RTAService::class.java)
    }
}
