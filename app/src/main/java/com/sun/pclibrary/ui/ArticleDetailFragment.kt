package com.sun.pclibrary.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import com.sun.base_libaray.data.BaseState
import com.sun.base_libaray.data.handleState
import com.sun.base_libaray.net.data.exception.Failure
import com.sun.base_libaray.net.data.exception.getMessage
import com.sun.base_libaray.net.data.exception.getCodeOrDefault
import com.sun.pclibrary.data.Article
import com.sun.pclibrary.databinding.FragmentArticleDetailBinding
import com.sun.pclibrary.viewmodel.ArticleViewModel

/**
 * 文章详情Fragment - 展示如何使用viewModels()代理
 */
class ArticleDetailFragment : Fragment() {

    private var _binding: FragmentArticleDetailBinding? = null
    private val binding get() = _binding!!
    
    // 使用viewModels()代理获取ViewModel
    private val viewModel: ArticleViewModel by viewModels()
    
    // 如果需要使用Activity级别的ViewModel（共享数据）
    // private val sharedViewModel: ArticleViewModel by activityViewModels()
    
    // 如果需要使用父Fragment的ViewModel
    // private val parentViewModel: ArticleViewModel by viewModels(ownerProducer = { requireParentFragment() })

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArticleDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupViews()
        observeData()
        
        // 加载数据
        viewModel.loadFirstPage()
    }

    private fun setupViews() {
        binding.btnRefresh.setOnClickListener {
            viewModel.refresh()
        }
        
        binding.btnLoadMore.setOnClickListener {
            viewModel.loadMore()
        }
    }

    private fun observeData() {
        // 观察文章状态 - 使用 handleState 简化状态处理
        viewModel.articleState.observe(viewLifecycleOwner) { state ->
            state.handleState(
                onLoading = {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.tvError.visibility = View.GONE
                },
                onSuccess = { articles ->
                    binding.progressBar.visibility = View.GONE
                    binding.tvError.visibility = View.GONE
                    binding.tvArticleCount.text = "文章数量: ${articles.size}"
                    // 这里可以更新UI显示文章列表
                },
                onError = { failure ->
                    val errorMessage = failure.getMessage()
                    val errorCode = failure.getCodeOrDefault()
                    
                    binding.progressBar.visibility = View.GONE
                    binding.tvError.apply {
                        text = "$errorMessage (错误代码: $errorCode)"
                        visibility = View.VISIBLE
                    }
                    Toast.makeText(context, errorMessage, Toast.LENGTH_LONG).show()
                },
                onEmpty = {
                    binding.progressBar.visibility = View.GONE
                    binding.tvError.apply {
                        text = "暂无数据"
                        visibility = View.VISIBLE
                    }
                }
            )
        }

        // 观察选中的文章
        viewModel.selectedArticle.observe(viewLifecycleOwner) { article ->
            article?.let {
                showArticleDetail(it)
            }
        }
    }

    private fun showArticleDetail(article: Article) {
        val message = """
            标题: ${article.title}
            作者: ${viewModel.getArticleAuthor(article)}
            分类: ${viewModel.getArticleCategory(article)}
            链接: ${viewModel.getArticleUrl(article)}
        """.trimIndent()

        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
        viewModel.clearSelectedArticle()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
