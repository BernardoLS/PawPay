package com.bernardols.network.interceptor

import com.bernardols.datastore.TokenManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager
): Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val requestBuilder = chain.request().newBuilder()
        val bearerToken = runBlocking {
            tokenManager.tokenFlow.first()
        }

        if (!bearerToken.isNullOrEmpty()) {
            requestBuilder.addHeader("Authorization", "Bearer $bearerToken")
        }
        requestBuilder.addHeader("Accept", "application/json")

        return chain.proceed(requestBuilder.build())
    }
}