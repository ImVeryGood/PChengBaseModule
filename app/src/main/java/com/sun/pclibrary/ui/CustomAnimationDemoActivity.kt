package com.sun.pclibrary.ui

import android.animation.*
import android.graphics.Path
import android.os.Bundle
import android.view.View
import android.view.animation.*
import androidx.appcompat.app.AppCompatActivity
import com.sun.pclibrary.databinding.ActivityCustomAnimationDemoBinding
import kotlin.math.*

/**
 * 自定义动画演示页面
 * 展示各种自定义动画效果
 */
class CustomAnimationDemoActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityCustomAnimationDemoBinding
    private var animators = mutableListOf<Animator>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCustomAnimationDemoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupUI()
        setupClickListeners()
    }
    
    private fun setupUI() {
        binding.toolbar.title = "自定义动画"
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
    
    override fun onDestroy() {
        super.onDestroy()
        cancelAllAnimators()
    }
    
    private fun setupClickListeners() {
        binding.btnPathAnimation.setOnClickListener { startPathAnimation() }
        binding.btnWaveAnimation.setOnClickListener { startWaveAnimation() }
        binding.btnBounceAnimation.setOnClickListener { startBounceAnimation() }
        binding.btnSpringAnimation.setOnClickListener { startSpringAnimation() }
        binding.btnParticleAnimation.setOnClickListener { startParticleAnimation() }
        binding.btnReset.setOnClickListener { resetAnimations() }
    }
    
    /**
     * 路径动画 - 沿着自定义路径移动
     */
    private fun startPathAnimation() {
        cancelAnimator(binding.viewPathAnimation)
        
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            val path = Path().apply {
                moveTo(0f, 0f)
                quadTo(200f, -200f, 400f, 0f)
                quadTo(600f, 200f, 800f, 0f)
            }
            
            val animator = ObjectAnimator.ofFloat(binding.viewPathAnimation, View.X, View.Y, path).apply {
                duration = 2000
                interpolator = AccelerateDecelerateInterpolator()
            }
            
            animators.add(animator)
            binding.tvPathStatus.text = "路径动画执行中..."
            animator.addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    binding.tvPathStatus.text = "路径动画完成"
                }
            })
            animator.start()
        } else {
            // API 21 以下的替代方案
            val animatorX = ObjectAnimator.ofFloat(binding.viewPathAnimation, "translationX", 0f, 400f, 0f)
            val animatorY = ObjectAnimator.ofFloat(binding.viewPathAnimation, "translationY", 0f, -200f, 200f, 0f)
            
            val set = AnimatorSet().apply {
                playTogether(animatorX, animatorY)
                duration = 2000
                interpolator = AccelerateDecelerateInterpolator()
            }
            
            animators.add(set)
            binding.tvPathStatus.text = "路径动画执行中..."
            set.addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    binding.tvPathStatus.text = "路径动画完成"
                }
            })
            set.start()
        }
    }
    
    /**
     * 波浪动画 - 模拟波浪效果
     */
    private fun startWaveAnimation() {
        cancelAnimator(binding.viewWaveAnimation)
        
        val animator = ValueAnimator.ofFloat(0f, 2 * PI.toFloat()).apply {
            duration = 2000
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.RESTART
            addUpdateListener { animation ->
                val value = animation.animatedValue as Float
                val offset = (sin(value) * 50).toFloat()
                binding.viewWaveAnimation.translationY = offset
                binding.viewWaveAnimation.alpha = 0.5f + (sin(value) * 0.5f).toFloat()
            }
        }
        
        animators.add(animator)
        binding.tvWaveStatus.text = "波浪动画执行中..."
        animator.start()
    }
    
    /**
     * 弹跳动画 - 模拟球落地弹跳
     */
    private fun startBounceAnimation() {
        cancelAnimator(binding.viewBounceAnimation)
        
        val animator = ObjectAnimator.ofFloat(binding.viewBounceAnimation, "translationY", 0f, 300f).apply {
            duration = 800
            interpolator = BounceInterpolator()
            repeatCount = 3
            repeatMode = ValueAnimator.RESTART
        }
        
        animators.add(animator)
        binding.tvBounceStatus.text = "弹跳动画执行中..."
        animator.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                binding.tvBounceStatus.text = "弹跳动画完成"
            }
        })
        animator.start()
    }
    
    /**
     * 弹簧动画 - 模拟弹簧效果
     */
    private fun startSpringAnimation() {
        cancelAnimator(binding.viewSpringAnimation)
        
        val set = AnimatorSet().apply {
            val scaleX = ObjectAnimator.ofFloat(binding.viewSpringAnimation, "scaleX", 1f, 1.5f, 1f)
            val scaleY = ObjectAnimator.ofFloat(binding.viewSpringAnimation, "scaleY", 1f, 1.5f, 1f)
            scaleX.interpolator = OvershootInterpolator(3f)
            scaleY.interpolator = OvershootInterpolator(3f)
            
            playTogether(scaleX, scaleY)
            duration = 1000
        }
        
        animators.add(set)
        binding.tvSpringStatus.text = "弹簧动画执行中..."
        set.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                binding.tvSpringStatus.text = "弹簧动画完成"
            }
        })
        set.start()
    }
    
    /**
     * 粒子动画 - 多个视图同时动画
     */
    private fun startParticleAnimation() {
        val views = listOf(
            binding.viewParticle1,
            binding.viewParticle2,
            binding.viewParticle3,
            binding.viewParticle4,
            binding.viewParticle5
        )
        
        views.forEach { view ->
            cancelAnimator(view)
            
            val angle = (views.indexOf(view) * 2 * PI / views.size).toFloat()
            val radius = 150f
            
            val animatorX = ObjectAnimator.ofFloat(
                view, "translationX",
                0f, cos(angle) * radius, 0f
            )
            val animatorY = ObjectAnimator.ofFloat(
                view, "translationY",
                0f, sin(angle) * radius, 0f
            )
            
            val set = AnimatorSet().apply {
                playTogether(animatorX, animatorY)
                duration = 1500
                interpolator = AccelerateDecelerateInterpolator()
            }
            
            animators.add(set)
            set.start()
        }
        
        binding.tvParticleStatus.text = "粒子动画执行中..."
        views[views.size - 1].animate().setListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                binding.tvParticleStatus.text = "粒子动画完成"
            }
        })
    }
    
    /**
     * 重置所有动画
     */
    private fun resetAnimations() {
        cancelAllAnimators()
        
        binding.viewPathAnimation.translationX = 0f
        binding.viewPathAnimation.translationY = 0f
        binding.viewWaveAnimation.translationY = 0f
        binding.viewWaveAnimation.alpha = 1f
        binding.viewBounceAnimation.translationY = 0f
        binding.viewSpringAnimation.scaleX = 1f
        binding.viewSpringAnimation.scaleY = 1f
        
        listOf(
            binding.viewParticle1,
            binding.viewParticle2,
            binding.viewParticle3,
            binding.viewParticle4,
            binding.viewParticle5
        ).forEach { view ->
            view.translationX = 0f
            view.translationY = 0f
        }
        
        binding.tvPathStatus.text = "点击按钮开始路径动画"
        binding.tvWaveStatus.text = "点击按钮开始波浪动画"
        binding.tvBounceStatus.text = "点击按钮开始弹跳动画"
        binding.tvSpringStatus.text = "点击按钮开始弹簧动画"
        binding.tvParticleStatus.text = "点击按钮开始粒子动画"
    }
    
    private fun cancelAnimator(view: View) {
        view.animate().cancel()
    }
    
    private fun cancelAllAnimators() {
        animators.forEach { it.cancel() }
        animators.clear()
        binding.viewPathAnimation.animate().cancel()
        binding.viewWaveAnimation.animate().cancel()
        binding.viewBounceAnimation.animate().cancel()
        binding.viewSpringAnimation.animate().cancel()
        listOf(
            binding.viewParticle1,
            binding.viewParticle2,
            binding.viewParticle3,
            binding.viewParticle4,
            binding.viewParticle5
        ).forEach { it.animate().cancel() }
    }
}

