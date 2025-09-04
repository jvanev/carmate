package com.jvanev.android.carmate.data.source.network

import okhttp3.Cookie
import okhttp3.CookieJar
import okhttp3.HttpUrl

class SessionCookieJar : CookieJar {
    private val cookieStore = mutableMapOf<String, List<Cookie>>()

    override fun loadForRequest(url: HttpUrl): List<Cookie> {
        return cookieStore[url.host] ?: emptyList()
    }

    override fun saveFromResponse(url: HttpUrl, cookies: List<Cookie>) {
        val host = url.host
        val existingCookies = cookieStore[host]?.toMutableList() ?: mutableListOf()

        existingCookies.removeAll { cookie ->
            cookies.any { it.name == cookie.name }
        }
        existingCookies.addAll(cookies)

        cookieStore[host] = existingCookies
    }
}
