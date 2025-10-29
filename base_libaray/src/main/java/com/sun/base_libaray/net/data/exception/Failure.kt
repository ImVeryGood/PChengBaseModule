package com.sun.base_libaray.net.data.exception

/**
 * 失败类型基类
 * 
 * @param errorMessage 错误消息
 * @param code 错误代码
 * @param backendError 后端错误信息
 */
sealed class Failure(
    val errorMessage: String,
    val code: String?,
    val backendError: Any?
) : Exception() {

    /** 网络连接错误 */
    object NetworkError : Failure("网络连接失败", "NETWORK_ERROR", null)
    
    /** 无数据内容错误 */
    object NoDataContent : Failure("暂无数据", "NO_DATA", null)
    
    /** 请求错误 - HTTP 400 */
    class BadRequest(
        errorMessage: String? = null,
        code: String? = null,
        backendError: Any? = null
    ) : Failure(errorMessage ?: "请求错误", code, backendError)
    
    /** 资源未找到 - HTTP 404 */
    class NotFound(
        errorMessage: String? = null,
        code: String? = null,
        backendError: Any? = null
    ) : Failure(errorMessage ?: "资源未找到", code, backendError)
    
    /** 业务错误 - HTTP 422 */
    class BusinessError(
        errorMessage: String? = null,
        code: String? = null,
        backendError: Any? = null
    ) : Failure(errorMessage ?: "业务错误", code, backendError)
    
    /** 服务器错误 - HTTP 500 */
    class ServerError(
        errorMessage: String? = null,
        code: String? = null,
        backendError: Any? = null
    ) : Failure(errorMessage ?: "服务器错误", code, backendError)
    
    /** 服务器集成错误 - HTTP 502 */
    class ServerIntegrationError(
        errorMessage: String? = null,
        code: String? = null,
        backendError: Any? = null
    ) : Failure(errorMessage ?: "服务器集成错误", code, backendError)
    
    /** 通用错误 */
    data class GenericError(
        val codeStatus: String? = null,
        val errorMessageCause: String? = null
    ) : Failure(
        errorMessage = errorMessageCause ?: "未知错误",
        code = codeStatus,
        backendError = null
    )
    
    /** 未知错误 */
    class UnknownError(
        errorMessage: String? = null,
        code: String? = null,
        backendError: Any? = null
    ) : Failure(errorMessage ?: "未知错误", code, backendError)

    //#region ----- custom equals and hashCode

    override fun equals(other: Any?): Boolean {
        return when {
            other !is Failure -> false
            this.javaClass.name != other.javaClass.name -> false
            this is GenericError && other is GenericError -> {
                codeStatus == other.codeStatus
                        && errorMessageCause == other.errorMessageCause
            }
            else -> {
                errorMessage == other.errorMessage
                        && code == other.code
                        && backendError == other.backendError
            }
        }
    }

    override fun hashCode(): Int {
        var result = errorMessage.hashCode()
        result = GENERATED_HASH_CODE_PRIME * result + (code?.hashCode() ?: 0)
        result = GENERATED_HASH_CODE_PRIME * result + (backendError?.hashCode() ?: 0)
        return result
    }

    //#endregion
}

private const val GENERATED_HASH_CODE_PRIME = 31

/**
 * Failure 扩展函数 - 简化错误信息获取
 */

/**
 * 获取错误消息（现在可以直接使用基类属性）
 */
fun Failure.getMessage(): String = errorMessage

/**
 * 获取错误代码（现在可以直接使用基类属性）
 */
fun Failure.getCode(): String? = code

/**
 * 获取默认错误代码（当 code 为 null 时）
 */
fun Failure.getCodeOrDefault(): String = code ?: when (this) {
    is Failure.NetworkError -> "NETWORK_ERROR"
    is Failure.NoDataContent -> "NO_DATA"
    is Failure.BadRequest -> "BAD_REQUEST"
    is Failure.NotFound -> "NOT_FOUND"
    is Failure.BusinessError -> "BUSINESS_ERROR"
    is Failure.ServerError -> "SERVER_ERROR"
    is Failure.ServerIntegrationError -> "SERVER_INTEGRATION_ERROR"
    is Failure.GenericError -> "GENERIC_ERROR"
    is Failure.UnknownError -> "UNKNOWN_ERROR"
}

/**
 * 获取后端错误信息（现在可以直接使用基类属性）
 */
fun Failure.getBackendError(): Any? = backendError

/**
 * 检查是否为网络错误
 */
fun Failure.isNetworkError(): Boolean = this is Failure.NetworkError

/**
 * 检查是否为服务器错误
 */
fun Failure.isServerError(): Boolean = this is Failure.ServerError || this is Failure.ServerIntegrationError

/**
 * 检查是否为业务错误
 */
fun Failure.isBusinessError(): Boolean = this is Failure.BusinessError

/**
 * 检查是否为客户端错误
 */
fun Failure.isClientError(): Boolean = this is Failure.BadRequest || this is Failure.NotFound
