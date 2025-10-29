package com.sun.pclibrary.api

import com.sun.pclibrary.data.ArticleListResponse
import com.sun.base_libaray.net.data.response.NetworkResponse
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * 文章API服务接口
 */
interface ArticleApiService {
    
    /**
     * 获取文章列表
     * @param page 页码，从0开始
     */
    @GET("article/list/{page}/json")
    suspend fun getArticles(@Path("page") page: Int): NetworkResponse<ArticleListResponse>
}