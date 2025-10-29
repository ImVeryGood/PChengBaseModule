package com.sun.pclibrary.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * 文章数据模型
 */
@JsonClass(generateAdapter = true)
data class Article(
    @Json(name = "id") val id: Int,
    @Json(name = "title") val title: String,
    @Json(name = "link") val link: String,
    @Json(name = "author") val author: String,
    @Json(name = "shareUser") val shareUser: String,
    @Json(name = "superChapterName") val superChapterName: String,
    @Json(name = "chapterName") val chapterName: String,
    @Json(name = "niceDate") val niceDate: String,
    @Json(name = "collect") val collect: Boolean,
    @Json(name = "fresh") val fresh: Boolean,
    @Json(name = "desc") val desc: String,
    @Json(name = "descMd") val descMd: String,
    @Json(name = "envelopePic") val envelopePic: String,
    @Json(name = "publishTime") val publishTime: Long,
    @Json(name = "zan") val zan: Int
)

/**
 * 文章列表响应
 */
@JsonClass(generateAdapter = true)
data class ArticleListResponse(
    @Json(name = "data") val data: ArticleListData?,
    @Json(name = "errorCode") val errorCode: Int,
    @Json(name = "errorMsg") val errorMsg: String
) {
    fun isSuccess() = errorCode == 0
}

/**
 * 文章列表数据
 */
@JsonClass(generateAdapter = true)
data class ArticleListData(
    @Json(name = "curPage") val curPage: Int,
    @Json(name = "datas") val datas: List<Article>,
    @Json(name = "offset") val offset: Int,
    @Json(name = "over") val over: Boolean,
    @Json(name = "pageCount") val pageCount: Int,
    @Json(name = "size") val size: Int,
    @Json(name = "total") val total: Int
)