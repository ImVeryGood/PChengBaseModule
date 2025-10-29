package com.sun.pclibrary.ui

import android.app.ActivityOptions
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.sun.pclibrary.databinding.ActivitySharedElementDemoBinding

/**
 * 共享元素过渡动画演示页面
 * 展示 Activity 切换时的共享元素过渡效果
 */
class SharedElementDemoActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivitySharedElementDemoBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySharedElementDemoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupUI()
        setupClickListeners()
    }
    
    private fun setupUI() {
        binding.toolbar.title = "共享元素过渡动画"
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        // 设置共享元素转换名称
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            binding.imageView1.transitionName = "shared_image_1"
            binding.imageView2.transitionName = "shared_image_2"
            binding.imageView3.transitionName = "shared_image_3"
            binding.cardView1.transitionName = "shared_card_1"
            binding.cardView2.transitionName = "shared_card_2"
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
    
    private fun setupClickListeners() {
        binding.cardView1.setOnClickListener {
            startDetailActivity(binding.imageView1, binding.cardView1, 1)
        }
        
        binding.cardView2.setOnClickListener {
            startDetailActivity(binding.imageView2, binding.cardView2, 2)
        }
        
        binding.btnTransitionDemo.setOnClickListener {
            startTransitionDemo()
        }
    }
    
    private fun startDetailActivity(imageView: View, cardView: View, index: Int) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            val intent = Intent(this, SharedElementDetailActivity::class.java).apply {
                putExtra("image_index", index)
            }
            
            val options = ActivityOptions.makeSceneTransitionAnimation(
                this,
                android.util.Pair(imageView, "shared_image_$index"),
                android.util.Pair(cardView, "shared_card_$index")
            )
            startActivity(intent, options.toBundle())
        } else {
            val intent = Intent(this, SharedElementDetailActivity::class.java).apply {
                putExtra("image_index", index)
            }
            startActivity(intent)
        }
    }
    
    private fun startTransitionDemo() {
        // 演示自定义过渡动画
        binding.tvDemoText.text = "执行共享元素过渡演示..."
        binding.imageView1.animate()
            .scaleX(1.2f)
            .scaleY(1.2f)
            .setDuration(300)
            .withEndAction {
                binding.imageView1.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(300)
                    .withEndAction {
                        binding.tvDemoText.text = "共享元素过渡演示完成"
                    }
            }
    }
}

