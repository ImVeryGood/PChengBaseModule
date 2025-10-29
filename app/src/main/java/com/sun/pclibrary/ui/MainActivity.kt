package com.sun.pclibrary.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.sun.base_libaray.data.BaseState
import com.sun.base_libaray.data.handleState
import com.sun.base_libaray.net.data.exception.Failure
import com.sun.base_libaray.net.data.exception.getMessage
import com.sun.base_libaray.net.data.exception.getCodeOrDefault
import com.sun.pclibrary.data.Article
import com.sun.pclibrary.databinding.ActivityMainBinding
import com.sun.pclibrary.viewmodel.ArticleViewModel

/**
 * 主Activity - 展示文章列表
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ArticleViewModel by viewModels()
    private lateinit var adapter: ArticleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        setupRecyclerView()
        observeData()

        // 加载第一页数据
        viewModel.loadFirstPage()
    }

    private fun setupUI() {
        // 设置标题和返回按钮
        binding.toolbar.title = "文章列表"
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun setupRecyclerView() {
        adapter = ArticleAdapter { article ->
            onArticleClick(article)
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
    }

    private fun observeData() {
        // 观察文章状态 - 使用 handleState 简化状态处理
        viewModel.articleState.observe(this) { state ->
            state.handleState(
                onLoading = {
                    binding.progressBar.visibility = android.view.View.VISIBLE
                    binding.tvError.visibility = android.view.View.GONE
                },
                onSuccess = { articles ->
                    binding.progressBar.visibility = android.view.View.GONE
                    binding.tvError.visibility = android.view.View.GONE
                    adapter.updateData(articles)
                },
                onError = { failure ->
                    val errorMessage = failure.getMessage()
                    val errorCode = failure.getCodeOrDefault()
                    
                    binding.progressBar.visibility = android.view.View.GONE
                    binding.tvError.apply {
                        text = "$errorMessage (错误代码: $errorCode)"
                        visibility = android.view.View.VISIBLE
                    }
                    Toast.makeText(this, errorMessage, Toast.LENGTH_LONG).show()
                }
            )
        }

        // 观察选中的文章
        viewModel.selectedArticle.observe(this) { article ->
            article?.let {
                showArticleDetail(it)
            }
        }
    }

    private fun onArticleClick(article: Article) {
        viewModel.selectArticle(article)
    }

    private fun showArticleDetail(article: Article) {
        val message = """
            标题: ${article.title}
            作者: ${viewModel.getArticleAuthor(article)}
            分类: ${viewModel.getArticleCategory(article)}
            链接: ${viewModel.getArticleUrl(article)}
        """.trimIndent()

        Toast.makeText(this, message, Toast.LENGTH_LONG).show()

        // 清除选中的文章
        viewModel.clearSelectedArticle()
    }
}