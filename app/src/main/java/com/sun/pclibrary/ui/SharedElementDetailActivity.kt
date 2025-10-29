package com.sun.pclibrary.ui

import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.sun.pclibrary.databinding.ActivitySharedElementDetailBinding

/**
 * 共享元素详情页面
 */
class SharedElementDetailActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivitySharedElementDetailBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySharedElementDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupUI()
        setupSharedElement()
    }
    
    private fun setupUI() {
        binding.toolbar.title = "详情页面"
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        val imageIndex = intent.getIntExtra("image_index", 1)
        binding.tvDetailText.text = "这是图片 $imageIndex 的详情页面"
    }
    
    private fun setupSharedElement() {
        val imageIndex = intent.getIntExtra("image_index", 1)
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            binding.imageView.transitionName = "shared_image_$imageIndex"
            binding.cardView.transitionName = "shared_card_$imageIndex"
        }
        
        supportPostponeEnterTransition()
        binding.imageView.post {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                supportStartPostponedEnterTransition()
            }
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finishAfterTransition()
        return true
    }
    
    override fun onBackPressed() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            finishAfterTransition()
        } else {
            super.onBackPressed()
        }
    }
}

