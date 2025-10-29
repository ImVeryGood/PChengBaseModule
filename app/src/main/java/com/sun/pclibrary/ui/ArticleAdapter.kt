package com.sun.pclibrary.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sun.pclibrary.data.Article
import com.sun.pclibrary.databinding.ItemArticleBinding

/**
 * 文章列表适配器
 */
class ArticleAdapter(
    private val onItemClick: (Article) -> Unit
) : RecyclerView.Adapter<ArticleAdapter.ArticleViewHolder>() {
    
    private var articles = mutableListOf<Article>()
    
    fun updateData(newArticles: List<Article>) {
        articles.clear()
        articles.addAll(newArticles)
        notifyDataSetChanged()
    }
    
    fun addData(newArticles: List<Article>) {
        val startPosition = articles.size
        articles.addAll(newArticles)
        notifyItemRangeInserted(startPosition, newArticles.size)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArticleViewHolder {
        val binding = ItemArticleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ArticleViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ArticleViewHolder, position: Int) {
        val article = articles[position]
        holder.bind(article)
    }
    
    override fun getItemCount(): Int = articles.size
    
    inner class ArticleViewHolder(
        private val binding: ItemArticleBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(article: Article) {
            binding.apply {
                tvTitle.text = article.title
                tvAuthor.text = if (article.author.isNotEmpty()) article.author else article.shareUser
                tvDate.text = article.niceDate
                tvCategory.text = "${article.superChapterName} / ${article.chapterName}"
                
                root.setOnClickListener {
                    onItemClick(article)
                }
            }
        }
    }
}