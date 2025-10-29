package com.sun.base_libaray.data

import com.sun.base_libaray.net.data.exception.Failure

/**
 * 通用状态密封类基类
 * @param T 数据类型
 */
sealed class BaseState<out T> {
    /**
     * 成功状态 - 包含数据
     */
    data class Success<out T>(val data: T) : BaseState<T>()

    /**
     * 错误状态 - 包含错误信息
     */
    data class Error(val failure: Failure) : BaseState<Nothing>()

    /**
     * 加载状态
     */
    object Loading : BaseState<Nothing>()

    /**
     * 空数据状态
     */
    object Empty : BaseState<Nothing>()
}

/**
 * 状态扩展函数
 */
fun <T> BaseState<T>.isLoading(): Boolean = this is BaseState.Loading
fun <T> BaseState<T>.isSuccess(): Boolean = this is BaseState.Success
fun <T> BaseState<T>.isError(): Boolean = this is BaseState.Error
fun <T> BaseState<T>.isEmpty(): Boolean = this is BaseState.Empty

/**
 * 获取数据的安全方法
 */
fun <T> BaseState<T>.getDataOrNull(): T? {
    return if (this is BaseState.Success) data else null
}

/**
 * 获取错误信息的安全方法
 */
fun <T> BaseState<T>.getErrorMessageOrNull(): String? {
    return if (this is BaseState.Error) {
        failure.errorMessage
    } else null
}

/**
 * 获取数据或默认值
 */
fun <T> BaseState<T>.getDataOrDefault(defaultValue: T): T {
    return getDataOrNull() ?: defaultValue
}

/**
 * 状态转换
 */
fun <T, R> BaseState<T>.map(transform: (T) -> R): BaseState<R> {
    return when (this) {
        is BaseState.Success -> BaseState.Success(transform(data))
        is BaseState.Error -> this
        is BaseState.Loading -> this
        is BaseState.Empty -> this
    }
}

/**
 * 状态过滤
 */
fun <T> BaseState<T>.filter(predicate: (T) -> Boolean): BaseState<T> {
    return when (this) {
        is BaseState.Success -> {
            if (predicate(data)) this else BaseState.Empty
        }

        else -> this
    }
}

/**
 * 状态处理 - 简化状态处理逻辑
 */
fun <T> BaseState<T>.handleState(
    onLoading: (() -> Unit)? = null,
    onSuccess: (T) -> Unit,
    onError: ((Failure) -> Unit)? = null,
    onEmpty: (() -> Unit)? = null
) {
    when (this) {
        is BaseState.Loading -> onLoading?.invoke()
        is BaseState.Success -> onSuccess(data)
        is BaseState.Error -> onError?.invoke(failure)
        is BaseState.Empty -> onEmpty?.invoke()
    }
}
