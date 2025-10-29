package com.sun.pclibrary.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sun.pclibrary.databinding.ActivityAnimationDemoBinding

/**
 * 动画演示入口页面 - 展示各种动画类型的入口
 */
class AnimationDemoActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAnimationDemoBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAnimationDemoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupUI()
        setupClickListeners()
    }
    
    private fun setupUI() {
        // 设置标题和返回按钮
        binding.toolbar.title = "动画演示"
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
    
    private fun setupClickListeners() {
        // 1. TransitionManager 动画
        binding.cardTransitionManager.setOnClickListener {
            startActivity(Intent(this, TransitionManagerDemoActivity::class.java))
        }
        
        // 2. View Animator 动画
        binding.cardViewAnimator.setOnClickListener {
            startActivity(Intent(this, ViewAnimatorDemoActivity::class.java))
        }
        
        // 3. Property Animator 动画
        binding.cardPropertyAnimator.setOnClickListener {
            startActivity(Intent(this, PropertyAnimatorDemoActivity::class.java))
        }
        
        // 4. RecyclerView 动画
        binding.cardRecyclerViewAnim.setOnClickListener {
            startActivity(Intent(this, RecyclerViewAnimDemoActivity::class.java))
        }
        
        // 5. 共享元素过渡动画
        binding.cardSharedElement.setOnClickListener {
            startActivity(Intent(this, SharedElementDemoActivity::class.java))
        }
        
        // 6. 自定义动画
        binding.cardCustomAnimation.setOnClickListener {
            startActivity(Intent(this, CustomAnimationDemoActivity::class.java))
        }
    }
    
    private fun showComingSoon(type: String) {
        android.widget.Toast.makeText(
            this, 
            "$type 即将上线", 
            android.widget.Toast.LENGTH_SHORT
        ).show()
    }
}



