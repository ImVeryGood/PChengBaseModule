package com.sun.base_libaray.net.network

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import com.sun.base_libaray.net.data.response.NetworkResponseCallAdapterFactory
import java.util.concurrent.TimeUnit


/**
 * 网络模块配置
 */
object NetworkModule {

    /**
     * 是否为调试模式，需要在应用启动时设置
     */
    var isDebug: Boolean = false
        private set

    /**
     * 默认基础URL
     */
    var defaultBaseUrl: String? = null
        private set

    /**
     * 初始化网络模块
     * @param debug 是否为调试模式
     * @param baseUrl 默认基础URL
     */
    fun init(debug: Boolean, baseUrl: String? = null) {
        isDebug = debug
        defaultBaseUrl = baseUrl
    }

    private val moshi: Moshi by lazy {
        Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .apply {
                if (isDebug) {
                    addInterceptor(createLoggingInterceptor())
                }
            }
            .addInterceptor(createHeaderInterceptor())
            .build()
    }

    private val retrofitInstances = mutableMapOf<String, Retrofit>()

    fun getRetrofit(baseUrl: String): Retrofit {
        return retrofitInstances.getOrPut(baseUrl) {
            Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(okHttpClient)
                .addConverterFactory(MoshiConverterFactory.create(moshi))
                .addCallAdapterFactory(NetworkResponseCallAdapterFactory())
                .build()
        }
    }

    inline fun <reified T> createApiService(baseUrl: String? = null): T {
        val url = baseUrl ?: defaultBaseUrl
        ?: throw IllegalStateException("请先调用 init() 方法设置默认 baseUrl，或者传入 baseUrl 参数")
        return getRetrofit(url).create(T::class.java)
    }


    private fun createLoggingInterceptor(): Interceptor = Interceptor { chain ->
        val request = chain.request()
        val start = System.currentTimeMillis()
        val response = chain.proceed(request)
        val cost = System.currentTimeMillis() - start
        println("🌐 ${request.method} ${request.url} -> ${response.code} (${cost}ms)")
        response
    }

    private fun createHeaderInterceptor(): Interceptor = Interceptor { chain ->
        val original = chain.request()
        val newRequest = original.newBuilder()
            .addHeader("Content-Type", "application/json")
            .addHeader("Accept", "application/json")
            .build()
        chain.proceed(newRequest)
    }
}
