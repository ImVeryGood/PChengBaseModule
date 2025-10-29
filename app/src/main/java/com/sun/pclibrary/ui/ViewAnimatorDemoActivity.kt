package com.sun.pclibrary.ui

import android.os.Bundle
import android.view.View
import android.view.animation.*
import androidx.appcompat.app.AppCompatActivity
import com.sun.pclibrary.databinding.ActivityViewAnimatorDemoBinding

/**
 * View Animator 视图动画演示页面
 * 展示 AlphaAnimation, TranslateAnimation, ScaleAnimation, RotateAnimation 等
 */
class ViewAnimatorDemoActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityViewAnimatorDemoBinding
    private var isAnimating = false
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewAnimatorDemoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupUI()
        setupClickListeners()
    }
    
    private fun setupUI() {
        binding.toolbar.title = "View Animator 动画"
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
    
    private fun setupClickListeners() {
        // 1. Alpha 淡入淡出动画
        binding.btnAlpha.setOnClickListener {
            startAlphaAnimation()
        }
        
        // 2. Translate 平移动画
        binding.btnTranslate.setOnClickListener {
            startTranslateAnimation()
        }
        
        // 3. Scale 缩放动画
        binding.btnScale.setOnClickListener {
            startScaleAnimation()
        }
        
        // 4. Rotate 旋转动画
        binding.btnRotate.setOnClickListener {
            startRotateAnimation()
        }
        
        // 5. 组合动画
        binding.btnCombine.setOnClickListener {
            startCombineAnimation()
        }
        
        // 6. 插值器演示
        binding.btnInterpolator.setOnClickListener {
            startInterpolatorDemo()
        }
        
        // 7. 重置动画
        binding.btnReset.setOnClickListener {
            resetAnimations()
        }
    }
    
    /**
     * Alpha 淡入淡出动画
     */
    private fun startAlphaAnimation() {
        if (isAnimating) return
        isAnimating = true
        
        val alphaAnim = AlphaAnimation(0f, 1f).apply {
            duration = 1000
            repeatCount = 1
            repeatMode = Animation.REVERSE
        }
        
        alphaAnim.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {}
            override fun onAnimationEnd(animation: Animation?) {
                isAnimating = false
                binding.tvAlphaStatus.text = "Alpha 动画完成"
            }
            override fun onAnimationRepeat(animation: Animation?) {}
        })
        
        binding.viewAlpha.startAnimation(alphaAnim)
        binding.tvAlphaStatus.text = "Alpha 淡入淡出动画中..."
    }
    
    /**
     * Translate 平移动画
     */
    private fun startTranslateAnimation() {
        if (isAnimating) return
        isAnimating = true
        
        val translateAnim = TranslateAnimation(
            Animation.RELATIVE_TO_SELF, 0f,
            Animation.RELATIVE_TO_SELF, 0.5f,
            Animation.RELATIVE_TO_SELF, 0f,
            Animation.RELATIVE_TO_SELF, 0f
        ).apply {
            duration = 800
            repeatCount = 1
            repeatMode = Animation.REVERSE
            interpolator = AccelerateDecelerateInterpolator()
        }
        
        translateAnim.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {}
            override fun onAnimationEnd(animation: Animation?) {
                isAnimating = false
                binding.tvTranslateStatus.text = "Translate 动画完成"
            }
            override fun onAnimationRepeat(animation: Animation?) {}
        })
        
        binding.viewTranslate.startAnimation(translateAnim)
        binding.tvTranslateStatus.text = "Translate 平移动画中..."
    }
    
    /**
     * Scale 缩放动画
     */
    private fun startScaleAnimation() {
        if (isAnimating) return
        isAnimating = true
        
        val scaleAnim = ScaleAnimation(
            1f, 1.5f, 1f, 1.5f,
            Animation.RELATIVE_TO_SELF, 0.5f,
            Animation.RELATIVE_TO_SELF, 0.5f
        ).apply {
            duration = 600
            repeatCount = 1
            repeatMode = Animation.REVERSE
            interpolator = OvershootInterpolator()
        }
        
        scaleAnim.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {}
            override fun onAnimationEnd(animation: Animation?) {
                isAnimating = false
                binding.tvScaleStatus.text = "Scale 动画完成"
            }
            override fun onAnimationRepeat(animation: Animation?) {}
        })
        
        binding.viewScale.startAnimation(scaleAnim)
        binding.tvScaleStatus.text = "Scale 缩放动画中..."
    }
    
    /**
     * Rotate 旋转动画
     */
    private fun startRotateAnimation() {
        if (isAnimating) return
        isAnimating = true
        
        val rotateAnim = RotateAnimation(
            0f, 360f,
            Animation.RELATIVE_TO_SELF, 0.5f,
            Animation.RELATIVE_TO_SELF, 0.5f
        ).apply {
            duration = 1000
            repeatCount = 1
            repeatMode = Animation.RESTART
            interpolator = LinearInterpolator()
        }
        
        rotateAnim.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {}
            override fun onAnimationEnd(animation: Animation?) {
                isAnimating = false
                binding.tvRotateStatus.text = "Rotate 动画完成"
            }
            override fun onAnimationRepeat(animation: Animation?) {}
        })
        
        binding.viewRotate.startAnimation(rotateAnim)
        binding.tvRotateStatus.text = "Rotate 旋转动画中..."
    }
    
    /**
     * 组合动画 - 同时执行多个动画
     */
    private fun startCombineAnimation() {
        if (isAnimating) return
        isAnimating = true
        
        val animationSet = AnimationSet(true).apply {
            interpolator = AccelerateDecelerateInterpolator()
            
            // Alpha
            addAnimation(AlphaAnimation(0.5f, 1f).apply { duration = 1000 })
            
            // Scale
            addAnimation(ScaleAnimation(
                0.8f, 1.2f, 0.8f, 1.2f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
            ).apply { duration = 1000 })
            
            // Rotate
            addAnimation(RotateAnimation(
                0f, 180f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
            ).apply { duration = 1000 })
        }
        
        animationSet.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {}
            override fun onAnimationEnd(animation: Animation?) {
                isAnimating = false
                binding.tvCombineStatus.text = "组合动画完成"
            }
            override fun onAnimationRepeat(animation: Animation?) {}
        })
        
        binding.viewCombine.startAnimation(animationSet)
        binding.tvCombineStatus.text = "组合动画执行中..."
    }
    
    /**
     * 插值器演示 - 展示不同插值器的效果
     */
    private fun startInterpolatorDemo() {
        if (isAnimating) return
        isAnimating = true
        
        val views = listOf(
            binding.viewInterpolator1 to LinearInterpolator(),
            binding.viewInterpolator2 to AccelerateInterpolator(),
            binding.viewInterpolator3 to DecelerateInterpolator(),
            binding.viewInterpolator4 to AccelerateDecelerateInterpolator(),
            binding.viewInterpolator5 to OvershootInterpolator(),
            binding.viewInterpolator6 to BounceInterpolator()
        )
        
        val interpolatorNames = listOf(
            "Linear", "Accelerate", "Decelerate",
            "AccelDecel", "Overshoot", "Bounce"
        )
        
        views.forEachIndexed { index, (view, interpolator) ->
            val translateAnim = TranslateAnimation(
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 0f,
                Animation.RELATIVE_TO_SELF, 0.6f
            ).apply {
                duration = 1000
                repeatCount = 1
                repeatMode = Animation.REVERSE
                this.interpolator = interpolator
            }
            
            if (index == views.size - 1) {
                translateAnim.setAnimationListener(object : Animation.AnimationListener {
                    override fun onAnimationStart(animation: Animation?) {}
                    override fun onAnimationEnd(animation: Animation?) {
                        isAnimating = false
                        binding.tvInterpolatorStatus.text = "插值器演示完成"
                    }
                    override fun onAnimationRepeat(animation: Animation?) {}
                })
            }
            
            view.postDelayed({
                view.startAnimation(translateAnim)
            }, index * 150L)
        }
        
        binding.tvInterpolatorStatus.text = "插值器演示中... (${interpolatorNames.joinToString(", ")})"
    }
    
    /**
     * 重置所有动画
     */
    private fun resetAnimations() {
        binding.viewAlpha.clearAnimation()
        binding.viewTranslate.clearAnimation()
        binding.viewScale.clearAnimation()
        binding.viewRotate.clearAnimation()
        binding.viewCombine.clearAnimation()
        
        listOf(
            binding.viewInterpolator1,
            binding.viewInterpolator2,
            binding.viewInterpolator3,
            binding.viewInterpolator4,
            binding.viewInterpolator5,
            binding.viewInterpolator6
        ).forEach { it.clearAnimation() }
        
        binding.viewAlpha.alpha = 1f
        binding.viewTranslate.translationX = 0f
        binding.viewTranslate.translationY = 0f
        binding.viewScale.scaleX = 1f
        binding.viewScale.scaleY = 1f
        binding.viewRotate.rotation = 0f
        binding.viewCombine.alpha = 1f
        binding.viewCombine.scaleX = 1f
        binding.viewCombine.scaleY = 1f
        binding.viewCombine.rotation = 0f
        
        isAnimating = false
        
        // 重置状态文字
        binding.tvAlphaStatus.text = "点击按钮开始 Alpha 动画"
        binding.tvTranslateStatus.text = "点击按钮开始 Translate 动画"
        binding.tvScaleStatus.text = "点击按钮开始 Scale 动画"
        binding.tvRotateStatus.text = "点击按钮开始 Rotate 动画"
        binding.tvCombineStatus.text = "点击按钮开始组合动画"
        binding.tvInterpolatorStatus.text = "点击按钮开始插值器演示"
    }
}

