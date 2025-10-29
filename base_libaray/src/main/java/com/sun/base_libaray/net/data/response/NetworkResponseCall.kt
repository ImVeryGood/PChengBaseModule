package com.sun.base_libaray.net.data.response

import com.sun.base_libaray.net.data.exception.Failure
import com.sun.base_libaray.net.data.entity.BackendErrorResponse
import com.squareup.moshi.Moshi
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

/**
 * NetworkResponseCall
 */
class NetworkResponseCall<T>(
    private val delegate: Call<T>
) : Call<NetworkResponse<T>> {

    override fun enqueue(callback: Callback<NetworkResponse<T>>) {
        delegate.enqueue(object : Callback<T> {
            override fun onResponse(call: Call<T>, response: Response<T>) {
                val body = response.body()
                val networkResponse = if (response.isSuccessful && body != null) {
                    NetworkResponse.Success(body)
                } else {
                    val errorBody = response.errorBody()?.string()
                    val backendError = parseErrorBody(errorBody)
                    val failure = when (response.code()) {
                        400 -> Failure.BadRequest(
                            errorMessage = backendError?.message,
                            code = backendError?.code,
                            backendError = backendError
                        )
                        404 -> Failure.NotFound(
                            errorMessage = backendError?.message,
                            code = backendError?.code,
                            backendError = backendError
                        )
                        500 -> Failure.ServerError(
                            errorMessage = backendError?.message,
                            code = backendError?.code,
                            backendError = backendError
                        )
                        else -> Failure.GenericError(
                            codeStatus = response.code().toString(),
                            errorMessageCause = backendError?.message
                        )
                    }
                    NetworkResponse.Error(failure)
                }
                callback.onResponse(this@NetworkResponseCall, Response.success(networkResponse))
            }

            override fun onFailure(call: Call<T>, t: Throwable) {
                val failure = when (t) {
                    is IOException -> Failure.NetworkError
                    else -> Failure.UnknownError(
                        errorMessage = t.message,
                        code = null,
                        backendError = null
                    )
                }
                callback.onResponse(this@NetworkResponseCall, Response.success(NetworkResponse.Error(failure)))
            }
        })
    }

    override fun execute(): Response<NetworkResponse<T>> {
        return try {
            val response = delegate.execute()
            val body = response.body()
            val networkResponse = if (response.isSuccessful && body != null) {
                NetworkResponse.Success(body)
            } else {
                val errorBody = response.errorBody()?.string()
                val backendError = parseErrorBody(errorBody)
                val failure = when (response.code()) {
                    400 -> Failure.BadRequest(
                        errorMessage = backendError?.message,
                        code = backendError?.code,
                        backendError = backendError
                    )
                    404 -> Failure.NotFound(
                        errorMessage = backendError?.message,
                        code = backendError?.code,
                        backendError = backendError
                    )
                    500 -> Failure.ServerError(
                        errorMessage = backendError?.message,
                        code = backendError?.code,
                        backendError = backendError
                    )
                    else -> Failure.GenericError(
                        codeStatus = response.code().toString(),
                        errorMessageCause = backendError?.message
                    )
                }
                NetworkResponse.Error(failure)
            }
            Response.success(networkResponse)
        } catch (t: Throwable) {
            val failure = when (t) {
                is IOException -> Failure.NetworkError
                else -> Failure.UnknownError(
                    errorMessage = t.message,
                    code = null,
                    backendError = null
                )
            }
            Response.success(NetworkResponse.Error(failure))
        }
    }

    override fun clone(): Call<NetworkResponse<T>> = NetworkResponseCall(delegate.clone())

    override fun request(): Request = delegate.request()

    override fun timeout(): Timeout = delegate.timeout()

    override fun isExecuted(): Boolean = delegate.isExecuted

    override fun isCanceled(): Boolean = delegate.isCanceled

    override fun cancel() = delegate.cancel()

    private fun parseErrorBody(errorBody: String?): BackendErrorResponse? {
        return try {
            if (errorBody.isNullOrEmpty()) return null
            val moshi = Moshi.Builder().build()
            val adapter = moshi.adapter(BackendErrorResponse::class.java)
            adapter.fromJson(errorBody)
        } catch (e: Exception) {
            null
        }
    }
}

/**
 * NetworkResponseCallAdapter 工厂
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

/**
 * NetworkResponseCallAdapter
 */
class NetworkResponseCallAdapter<T>(private val successBodyType: Type) : CallAdapter<T, Call<NetworkResponse<T>>> {
    override fun responseType(): Type = successBodyType

    override fun adapt(call: Call<T>): Call<NetworkResponse<T>> = NetworkResponseCall(call)
}
