package com.sun.base_libaray.net.network

import com.sun.base_libaray.net.data.response.NetworkResponse
import com.sun.base_libaray.net.data.exception.Failure
import okhttp3.Request
import okio.Timeout
import retrofit2.Call
import retrofit2.CallAdapter
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import java.io.IOException
import java.lang.reflect.ParameterizedType
import java.lang.reflect.Type
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

/**
 * 简化的 NetworkResponseCall - 只处理网络层异常
 */
class NetworkResponseCall<T>(
    private val delegate: Call<T>
) : Call<NetworkResponse<T>> {

    override fun enqueue(callback: Callback<NetworkResponse<T>>) {
        delegate.enqueue(object : Callback<T> {
            override fun onResponse(call: Call<T>, response: Response<T>) {
                val networkResponse = if (response.isSuccessful && response.body() != null) {
                    NetworkResponse.Success(response.body()!!)
                } else {
                    NetworkResponse.Error(createHttpFailure(response.code(), response.message()))
                }
                callback.onResponse(this@NetworkResponseCall, Response.success(networkResponse))
            }

            override fun onFailure(call: Call<T>, t: Throwable) {
                val failure = createNetworkFailure(t)
                callback.onResponse(this@NetworkResponseCall, Response.success(NetworkResponse.Error(failure)))
            }
        })
    }

    override fun execute(): Response<NetworkResponse<T>> {
        return try {
            val response = delegate.execute()
            val networkResponse = if (response.isSuccessful && response.body() != null) {
                NetworkResponse.Success(response.body()!!)
            } else {
                NetworkResponse.Error(createHttpFailure(response.code(), response.message()))
            }
            Response.success(networkResponse)
        } catch (t: Throwable) {
            val failure = createNetworkFailure(t)
            Response.success(NetworkResponse.Error(failure))
        }
    }

    private fun createHttpFailure(code: Int, message: String?): Failure {
        return when (code) {
            in 400..499 -> Failure.BadRequest(errorMessage = message, code = code.toString())
            in 500..599 -> Failure.ServerError(errorMessage = message, code = code.toString())
            else -> Failure.GenericError(codeStatus = code.toString(), errorMessageCause = message)
        }
    }

    private fun createNetworkFailure(throwable: Throwable): Failure {
        return when (throwable) {
            is SocketTimeoutException -> Failure.UnknownError(errorMessage = "请求超时")
            is UnknownHostException -> Failure.NetworkError
            is ConnectException -> Failure.NetworkError
            is IOException -> Failure.NetworkError
            else -> Failure.UnknownError(errorMessage = throwable.message)
        }
    }

    override fun clone(): Call<NetworkResponse<T>> = NetworkResponseCall(delegate.clone())
    override fun request(): Request = delegate.request()
    override fun timeout(): Timeout = delegate.timeout()
    override fun isExecuted(): Boolean = delegate.isExecuted()
    override fun isCanceled(): Boolean = delegate.isCanceled()
    override fun cancel() = delegate.cancel()
}

/**
 * 简化的 CallAdapter 工厂
 */
class NetworkResponseCallAdapterFactory : CallAdapter.Factory() {
    override fun get(
        returnType: Type,
        annotations: Array<Annotation>,
        retrofit: Retrofit
    ): CallAdapter<*, *>? {
        if (getRawType(returnType) != Call::class.java) return null
        check(returnType is ParameterizedType) { "Call return type must be parameterized as Call<NetworkResponse<Foo>> or Call<NetworkResponse<out Foo>>." }
        val responseType = getParameterUpperBound(0, returnType)
        if (getRawType(responseType) != NetworkResponse::class.java) return null
        check(responseType is ParameterizedType) { "Response must be parameterized as NetworkResponse<Foo> or NetworkResponse<out Foo>." }
        val successBodyType = getParameterUpperBound(0, responseType)
        return NetworkResponseCallAdapter<Any>(successBodyType)
    }
}

class NetworkResponseCallAdapter<T>(private val successBodyType: Type) : CallAdapter<T, Call<NetworkResponse<T>>> {
    override fun responseType(): Type = successBodyType
    override fun adapt(call: Call<T>): Call<NetworkResponse<T>> = NetworkResponseCall(call)
}
