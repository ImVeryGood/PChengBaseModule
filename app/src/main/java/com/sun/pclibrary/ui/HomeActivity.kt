package com.sun.pclibrary.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sun.pclibrary.databinding.ActivityHomeBinding

/**
 * 首页 - 工具展示入口
 */
class HomeActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityHomeBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupUI()
        setupClickListeners()
    }
    
    private fun setupUI() {
        // 设置标题
        binding.toolbar.title = "PCheng 工具库"
        setSupportActionBar(binding.toolbar)
    }
    
    private fun setupClickListeners() {
        // 网络请求工具 - 文章列表演示
        binding.cardArticleList.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
        
        // 网络请求工具 - 其他功能
        binding.cardNetworkTool.setOnClickListener {
            // TODO: 实现其他网络请求工具
            showComingSoon("网络请求工具")
        }
        
        // 图片处理工具
        binding.cardImageTool.setOnClickListener {
            // TODO: 实现图片处理工具
            showComingSoon("图片处理工具")
        }
        
        // 数据存储工具
        binding.cardStorageTool.setOnClickListener {
            // TODO: 实现数据存储工具
            showComingSoon("数据存储工具")
        }
        
        // 加密解密工具
        binding.cardCryptoTool.setOnClickListener {
            // TODO: 实现加密解密工具
            showComingSoon("加密解密工具")
        }
        
        // 动画演示工具
        binding.cardAnimationDemo.setOnClickListener {
            startActivity(Intent(this, AnimationDemoActivity::class.java))
        }
    }
    
    private fun showComingSoon(toolName: String) {
        android.widget.Toast.makeText(this, "$toolName 即将上线", android.widget.Toast.LENGTH_SHORT).show()
    }
}
