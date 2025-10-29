package com.sun.base_libaray.net.data.entity

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * 后端错误响应实体
 */
@JsonClass(generateAdapter = true)
data class BackendErrorResponse(
    @Json(name = "message") val message: String? = null,
    @Json(name = "code") val code: String? = null,
    @Json(name = "error") val error: String? = null,
    @Json(name = "status") val status: Int? = null
)
