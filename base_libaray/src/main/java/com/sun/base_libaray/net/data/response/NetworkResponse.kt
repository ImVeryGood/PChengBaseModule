package com.sun.base_libaray.net.data.response

import com.sun.base_libaray.net.data.exception.Failure

/**
 * 网络响应封装类 - 按照 cidadematarazzo 项目结构
 * @param T 数据类型
 */
sealed class NetworkResponse<out T> {
    data class Success<out T>(val value: T) : NetworkResponse<T>()
    data class Error(val exception: Failure? = null) : NetworkResponse<Nothing>()
}

/**
 * 将 NetworkResponse 转换为 ResultWrapper
 */
fun <T> NetworkResponse<T>.toResult(): ResultWrapper<T> =
    when (this) {
        is NetworkResponse.Success -> {
            ResultWrapper.Success(this.value)
        }
        is NetworkResponse.Error -> {
            ResultWrapper.Error(failure = this.exception ?: Failure.GenericError())
        }
    }
