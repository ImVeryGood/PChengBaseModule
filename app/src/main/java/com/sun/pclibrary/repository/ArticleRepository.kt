package com.sun.pclibrary.repository

import com.sun.base_libaray.net.data.response.ResultWrapper
import com.sun.base_libaray.net.data.response.toResult
import com.sun.base_libaray.net.network.NetworkModule
import com.sun.pclibrary.api.ArticleApiService
import com.sun.pclibrary.data.ArticleListResponse

/**
 * 文章数据仓库
 */
class ArticleRepository {

    private val apiService = NetworkModule.createApiService<ArticleApiService>(
        baseUrl = "https://www.wanandroid.com/",
    )

    /**
     * 获取文章列表（分页）
     */
    suspend fun getArticles(page: Int): ResultWrapper<ArticleListResponse> {
        return apiService.getArticles(page).toResult()
    }
}