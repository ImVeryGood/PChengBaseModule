package com.sun.base_libaray.net.data.response

import com.sun.base_libaray.net.data.exception.Failure

/**
 * 结果包装类 - 按照 cidadematarazzo 项目结构
 * @param T 数据类型
 */
sealed class ResultWrapper<out T> {
    data class Success<out T>(val value: T) : ResultWrapper<T>()
    data class Error(val failure: Failure) : ResultWrapper<Nothing>()

    /**
     * 映射数据
     */
    fun <M> map(mapper: (T) -> M): ResultWrapper<M> = when (this) {
        is Success -> Success(mapper(value))
        is Error -> Error(failure = failure)
    }

    /**
     * 是否成功
     */
    fun isSuccessful() = this is Success

    /**
     * 是否失败
     */
    fun isError() = this is Error

    /**
     * 转换为成功结果
     */
    fun toSuccess() = this as Success

    /**
     * 转换为错误结果
     */
    fun toError() = this as Error
}

/**
 * 成功回调
 */
inline fun <T> ResultWrapper<T>.onSuccess(action: (value: T) -> Unit): ResultWrapper<T> {
    if (this is ResultWrapper.Success<T>) {
        action(value)
    }
    return this
}

/**
 * 失败回调
 */
inline fun <T> ResultWrapper<T>.onFailure(action: (failure: Failure) -> Unit): ResultWrapper<T> {
    if (this is ResultWrapper.Error) {
        action(failure)
    }
    return this
}
