package com.sun.pclibrary.ui

import android.os.Bundle
import android.transition.TransitionManager
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.OvershootInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.sun.pclibrary.databinding.ActivityTransitionManagerDemoBinding

/**
 * TransitionManager 动画演示页面 - 展示 TransitionManager.beginDelayedTransition 的使用
 */
class TransitionManagerDemoActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityTransitionManagerDemoBinding
    private var isExpanded = false
    private var isCardVisible = true
    private var isListExpanded = false
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTransitionManagerDemoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupUI()
        setupClickListeners()
    }
    
    private fun setupUI() {
        // 设置标题和返回按钮
        binding.toolbar.title = "TransitionManager 动画"
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
    
    private fun setupClickListeners() {
        // 1. 展开/收缩动画
        binding.btnExpand.setOnClickListener {
            toggleExpandAnimation()
        }
        
        // 2. 显示/隐藏卡片动画
        binding.btnToggleCard.setOnClickListener {
            toggleCardVisibility()
        }
        
        // 3. 列表展开/收缩动画
        binding.btnToggleList.setOnClickListener {
            toggleListExpansion()
        }
        
        // 4. 重新排列动画
        binding.btnRearrange.setOnClickListener {
            rearrangeItems()
        }
        
        // 5. 颜色变化动画
        binding.btnColorChange.setOnClickListener {
            changeColors()
        }
        
        // 6. 重置所有动画
        binding.btnReset.setOnClickListener {
            resetAllAnimations()
        }
    }
    
    /**
     * 展开/收缩动画演示
     */
    private fun toggleExpandAnimation() {
        // 开始延迟过渡动画
        TransitionManager.beginDelayedTransition(
            binding.containerExpand,
            android.transition.ChangeBounds().apply {
                duration = 500
                interpolator = AccelerateDecelerateInterpolator()
            }
        )
        
        isExpanded = !isExpanded
        
        if (isExpanded) {
            // 展开状态
            binding.expandableContent.visibility = View.VISIBLE
            binding.btnExpand.text = "收缩"
            binding.tvExpandStatus.text = "已展开 - 内容区域显示"
        } else {
            // 收缩状态
            binding.expandableContent.visibility = View.GONE
            binding.btnExpand.text = "展开"
            binding.tvExpandStatus.text = "已收缩 - 内容区域隐藏"
        }
    }
    
    /**
     * 卡片显示/隐藏动画演示
     */
    private fun toggleCardVisibility() {
        // 使用淡入淡出动画
        TransitionManager.beginDelayedTransition(
            binding.containerCard,
            android.transition.Fade().apply {
                duration = 300
                interpolator = OvershootInterpolator()
            }
        )
        
        isCardVisible = !isCardVisible
        
        if (isCardVisible) {
            binding.cardDemo.visibility = View.VISIBLE
            binding.btnToggleCard.text = "隐藏卡片"
            binding.tvCardStatus.text = "卡片已显示"
        } else {
            binding.cardDemo.visibility = View.GONE
            binding.btnToggleCard.text = "显示卡片"
            binding.tvCardStatus.text = "卡片已隐藏"
        }
    }
    
    /**
     * 列表展开/收缩动画演示
     */
    private fun toggleListExpansion() {
        // 使用滑动和缩放组合动画
        TransitionManager.beginDelayedTransition(
            binding.containerList,
            android.transition.TransitionSet().apply {
                addTransition(android.transition.Slide().apply {
                    slideEdge = android.view.Gravity.TOP
                })
                addTransition(android.transition.ChangeBounds())
                duration = 400
                interpolator = AccelerateDecelerateInterpolator()
            }
        )
        
        isListExpanded = !isListExpanded
        
        if (isListExpanded) {
            // 展开列表
            binding.listItem1.visibility = View.VISIBLE
            binding.listItem2.visibility = View.VISIBLE
            binding.listItem3.visibility = View.VISIBLE
            binding.btnToggleList.text = "收缩列表"
            binding.tvListStatus.text = "列表已展开 - 显示所有项目"
        } else {
            // 收缩列表
            binding.listItem1.visibility = View.GONE
            binding.listItem2.visibility = View.GONE
            binding.listItem3.visibility = View.GONE
            binding.btnToggleList.text = "展开列表"
            binding.tvListStatus.text = "列表已收缩 - 隐藏项目"
        }
    }
    
    /**
     * 重新排列项目动画演示
     */
    private fun rearrangeItems() {
        // 使用移动和缩放动画
        TransitionManager.beginDelayedTransition(
            binding.containerRearrange,
            android.transition.TransitionSet().apply {
                addTransition(android.transition.ChangeBounds())
                addTransition(android.transition.ChangeTransform())
                duration = 600
                interpolator = OvershootInterpolator()
            }
        )
        
        // 交换两个项目的位置
        val layoutParams1 = binding.item1.layoutParams as android.widget.LinearLayout.LayoutParams
        val layoutParams2 = binding.item2.layoutParams as android.widget.LinearLayout.LayoutParams
        
        val weight1 = layoutParams1.weight
        val weight2 = layoutParams2.weight
        
        layoutParams1.weight = weight2
        layoutParams2.weight = weight1
        
        binding.item1.layoutParams = layoutParams1
        binding.item2.layoutParams = layoutParams2
        
        binding.tvRearrangeStatus.text = "项目已重新排列 - 权重已交换"
    }
    
    /**
     * 颜色变化动画演示
     */
    private fun changeColors() {
        // 使用颜色变化动画
        TransitionManager.beginDelayedTransition(
            binding.containerColor,
            android.transition.TransitionSet().apply {
                addTransition(android.transition.ChangeBounds())
                addTransition(android.transition.ChangeClipBounds())
                duration = 350
                interpolator = AccelerateDecelerateInterpolator()
            }
        )
        
        // 随机改变颜色
        val colors = listOf(
            android.graphics.Color.parseColor("#FF6B6B"),
            android.graphics.Color.parseColor("#4ECDC4"),
            android.graphics.Color.parseColor("#45B7D1"),
            android.graphics.Color.parseColor("#96CEB4"),
            android.graphics.Color.parseColor("#FFEAA7")
        )
        
        val randomColor = colors.random()
        binding.colorBox.setBackgroundColor(randomColor)
        
        // 改变尺寸
        val layoutParams = binding.colorBox.layoutParams
        val newSize = (200..400).random()
        layoutParams.width = newSize
        layoutParams.height = newSize
        binding.colorBox.layoutParams = layoutParams
        
        binding.tvColorStatus.text = "颜色和尺寸已改变 - 大小: ${newSize}px"
    }
    
    /**
     * 重置所有动画状态
     */
    private fun resetAllAnimations() {
        // 重置展开状态
        TransitionManager.beginDelayedTransition(binding.containerExpand)
        isExpanded = false
        binding.expandableContent.visibility = View.GONE
        binding.btnExpand.text = "展开"
        binding.tvExpandStatus.text = "已收缩 - 内容区域隐藏"
        
        // 重置卡片状态
        TransitionManager.beginDelayedTransition(binding.containerCard)
        isCardVisible = true
        binding.cardDemo.visibility = View.VISIBLE
        binding.btnToggleCard.text = "隐藏卡片"
        binding.tvCardStatus.text = "卡片已显示"
        
        // 重置列表状态
        TransitionManager.beginDelayedTransition(binding.containerList)
        isListExpanded = false
        binding.listItem1.visibility = View.GONE
        binding.listItem2.visibility = View.GONE
        binding.listItem3.visibility = View.GONE
        binding.btnToggleList.text = "展开列表"
        binding.tvListStatus.text = "列表已收缩 - 隐藏项目"
        
        // 重置颜色状态
        TransitionManager.beginDelayedTransition(binding.containerColor)
        binding.colorBox.setBackgroundColor(android.graphics.Color.parseColor("#E17055"))
        val layoutParams = binding.colorBox.layoutParams
        layoutParams.width = 200
        layoutParams.height = 200
        binding.colorBox.layoutParams = layoutParams
        binding.tvColorStatus.text = "颜色和尺寸已重置"
        
        binding.tvRearrangeStatus.text = "所有动画已重置"
    }
}

