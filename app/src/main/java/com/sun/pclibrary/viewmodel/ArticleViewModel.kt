package com.sun.pclibrary.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.sun.base_libaray.net.data.exception.Failure
import com.sun.base_libaray.net.data.response.onFailure
import com.sun.base_libaray.net.data.response.onSuccess
import com.sun.base_libaray.net.viewmodel.BaseViewModel
import com.sun.base_libaray.data.BaseState
import com.sun.pclibrary.data.Article
import com.sun.pclibrary.data.ArticleListResponse
import com.sun.pclibrary.repository.ArticleRepository

/**
 * 文章列表ViewModel
 */
class ArticleViewModel : BaseViewModel() {

    private val repository = ArticleRepository()

    private val _articleState = MutableLiveData<BaseState<List<Article>>>()
    val articleState: LiveData<BaseState<List<Article>>> = _articleState
    
    private val _selectedArticle = MutableLiveData<Article?>()
    val selectedArticle: LiveData<Article?> = _selectedArticle

    private var currentPage = 1
    private val pageSize = 20
    private var isFirstLoad = true

    /**
     * 加载第一页
     */
    fun loadFirstPage() {
        currentPage = 1
        isFirstLoad = true
        loadData(currentPage, pageSize)
    }

    /**
     * 加载更多
     */
    fun loadMore() {
        currentPage++
        loadData(currentPage, pageSize)
    }

    /**
     * 刷新
     */
    fun refresh() {
        loadFirstPage()
    }

    /**
     * 加载数据
     */
    private fun loadData(page: Int, pageSize: Int) {
        execute {
            _articleState.postValue(BaseState.Loading)
            
            repository.getArticles(page - 1) // 玩Android API 页码从0开始
                .onSuccess { response ->
                    handleSuccess(response)
                }
                .onFailure { failure ->
                    handleFailure(failure)
                }
        }
    }

    /**
     * 处理成功结果
     */
    private fun handleSuccess(response: ArticleListResponse) {
        if (response.isSuccess()) {
            val articleData = response.data
            if (articleData != null && articleData.datas.isNotEmpty()) {
                val articles = articleData.datas
                if (isFirstLoad) {
                    _articleState.postValue(BaseState.Success(articles))
                    isFirstLoad = false
                } else {
                    val currentList = (_articleState.value as? BaseState.Success<List<Article>>)?.data?.toMutableList() ?: mutableListOf()
                    currentList.addAll(articles)
                    _articleState.postValue(BaseState.Success(currentList))
                }
            } else {
                _articleState.postValue(BaseState.Empty)
            }
        } else {
            _articleState.postValue(BaseState.Error(Failure.BusinessError(response.errorMsg.ifEmpty { "业务错误" })))
        }
    }

    /**
     * 处理失败结果
     */
    private fun handleFailure(failure: Failure) {
        _articleState.postValue(BaseState.Error(failure))
    }

    /**
     * 选择文章
     */
    fun selectArticle(article: Article) {
        _selectedArticle.value = article
    }

    /**
     * 清除选中的文章
     */
    fun clearSelectedArticle() {
        _selectedArticle.value = null
    }

    /**
     * 获取文章URL
     */
    fun getArticleUrl(article: Article): String {
        return article.link
    }

    /**
     * 获取文章作者
     */
    fun getArticleAuthor(article: Article): String {
        return article.author.ifEmpty {
            article.shareUser
        }
    }

    /**
     * 获取文章分类
     */
    fun getArticleCategory(article: Article): String {
        return "${article.superChapterName} / ${article.chapterName}"
    }

}