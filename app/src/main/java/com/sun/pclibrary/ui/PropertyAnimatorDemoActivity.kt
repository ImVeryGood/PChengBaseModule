package com.sun.pclibrary.ui

import android.animation.*
import android.os.Bundle
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.OvershootInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.sun.pclibrary.databinding.ActivityPropertyAnimatorDemoBinding

/**
 * Property Animator 属性动画演示页面
 * 展示 ObjectAnimator, ValueAnimator, AnimatorSet 等
 */
class PropertyAnimatorDemoActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityPropertyAnimatorDemoBinding
    private var animators = mutableListOf<Animator>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPropertyAnimatorDemoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupUI()
        setupClickListeners()
    }
    
    private fun setupUI() {
        binding.toolbar.title = "Property Animator 动画"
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
        binding.btnAlphaAnim.setOnClickListener { startAlphaAnimator() }
        binding.btnTranslationAnim.setOnClickListener { startTranslationAnimator() }
        binding.btnScaleAnim.setOnClickListener { startScaleAnimator() }
        binding.btnRotationAnim.setOnClickListener { startRotationAnimator() }
        binding.btnValueAnimator.setOnClickListener { startValueAnimator() }
        binding.btnAnimatorSet.setOnClickListener { startAnimatorSet() }
        binding.btnReset.setOnClickListener { resetAnimations() }
    }
    
    /**
     * Alpha 属性动画
     */
    private fun startAlphaAnimator() {
        cancelAnimator(binding.viewAlphaAnim)
        val animator = ObjectAnimator.ofFloat(binding.viewAlphaAnim, "alpha", 1f, 0f, 1f).apply {
            duration = 1000
            repeatCount = 1
            repeatMode = ValueAnimator.REVERSE
            interpolator = AccelerateDecelerateInterpolator()
        }
        animators.add(animator)
        binding.tvAlphaAnimStatus.text = "Alpha 动画执行中..."
        animator.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                binding.tvAlphaAnimStatus.text = "Alpha 动画完成"
            }
        })
        animator.start()
    }
    
    /**
     * Translation 属性动画
     */
    private fun startTranslationAnimator() {
        cancelAnimator(binding.viewTranslationAnim)
        val animatorX = ObjectAnimator.ofFloat(binding.viewTranslationAnim, "translationX", 0f, 200f, 0f)
        val animatorY = ObjectAnimator.ofFloat(binding.viewTranslationAnim, "translationY", 0f, 200f, 0f)
        
        val set = AnimatorSet().apply {
            playTogether(animatorX, animatorY)
            duration = 1000
            interpolator = OvershootInterpolator()
        }
        animators.add(set)
        binding.tvTranslationAnimStatus.text = "Translation 动画执行中..."
        set.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                binding.tvTranslationAnimStatus.text = "Translation 动画完成"
            }
        })
        set.start()
    }
    
    /**
     * Scale 属性动画
     */
    private fun startScaleAnimator() {
        cancelAnimator(binding.viewScaleAnim)
        val animatorX = ObjectAnimator.ofFloat(binding.viewScaleAnim, "scaleX", 1f, 1.5f, 1f)
        val animatorY = ObjectAnimator.ofFloat(binding.viewScaleAnim, "scaleY", 1f, 1.5f, 1f)
        
        val set = AnimatorSet().apply {
            playTogether(animatorX, animatorY)
            duration = 800
            interpolator = OvershootInterpolator(2f)
        }
        animators.add(set)
        binding.tvScaleAnimStatus.text = "Scale 动画执行中..."
        set.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                binding.tvScaleAnimStatus.text = "Scale 动画完成"
            }
        })
        set.start()
    }
    
    /**
     * Rotation 属性动画
     */
    private fun startRotationAnimator() {
        cancelAnimator(binding.viewRotationAnim)
        val animator = ObjectAnimator.ofFloat(binding.viewRotationAnim, "rotation", 0f, 360f).apply {
            duration = 1000
            repeatCount = 1
            repeatMode = ValueAnimator.RESTART
        }
        animators.add(animator)
        binding.tvRotationAnimStatus.text = "Rotation 动画执行中..."
        animator.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                binding.tvRotationAnimStatus.text = "Rotation 动画完成"
            }
        })
        animator.start()
    }
    
    /**
     * ValueAnimator 演示
     */
    private fun startValueAnimator() {
        val animator = ValueAnimator.ofFloat(0f, 360f).apply {
            duration = 2000
            addUpdateListener { animation ->
                val value = animation.animatedValue as Float
                binding.viewValueAnimator.rotation = value
                binding.viewValueAnimator.alpha = (value / 360f)
            }
        }
        animators.add(animator)
        binding.tvValueAnimatorStatus.text = "ValueAnimator 执行中..."
        animator.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                binding.tvValueAnimatorStatus.text = "ValueAnimator 完成"
            }
        })
        animator.start()
    }
    
    /**
     * AnimatorSet 组合动画
     */
    private fun startAnimatorSet() {
        cancelAnimator(binding.viewAnimatorSet)
        
        val alpha = ObjectAnimator.ofFloat(binding.viewAnimatorSet, "alpha", 0.5f, 1f, 0.5f)
        val scaleX = ObjectAnimator.ofFloat(binding.viewAnimatorSet, "scaleX", 0.8f, 1.2f, 0.8f)
        val scaleY = ObjectAnimator.ofFloat(binding.viewAnimatorSet, "scaleY", 0.8f, 1.2f, 0.8f)
        val rotation = ObjectAnimator.ofFloat(binding.viewAnimatorSet, "rotation", 0f, 180f, 0f)
        
        val set = AnimatorSet().apply {
            playTogether(alpha, scaleX, scaleY, rotation)
            duration = 1500
            interpolator = AccelerateDecelerateInterpolator()
        }
        animators.add(set)
        binding.tvAnimatorSetStatus.text = "AnimatorSet 执行中..."
        set.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                binding.tvAnimatorSetStatus.text = "AnimatorSet 完成"
            }
        })
        set.start()
    }
    
    /**
     * 重置所有动画
     */
    private fun resetAnimations() {
        cancelAllAnimators()
        
        binding.viewAlphaAnim.alpha = 1f
        binding.viewTranslationAnim.translationX = 0f
        binding.viewTranslationAnim.translationY = 0f
        binding.viewScaleAnim.scaleX = 1f
        binding.viewScaleAnim.scaleY = 1f
        binding.viewRotationAnim.rotation = 0f
        binding.viewValueAnimator.rotation = 0f
        binding.viewValueAnimator.alpha = 1f
        binding.viewAnimatorSet.alpha = 1f
        binding.viewAnimatorSet.scaleX = 1f
        binding.viewAnimatorSet.scaleY = 1f
        binding.viewAnimatorSet.rotation = 0f
        
        binding.tvAlphaAnimStatus.text = "点击按钮开始 Alpha 动画"
        binding.tvTranslationAnimStatus.text = "点击按钮开始 Translation 动画"
        binding.tvScaleAnimStatus.text = "点击按钮开始 Scale 动画"
        binding.tvRotationAnimStatus.text = "点击按钮开始 Rotation 动画"
        binding.tvValueAnimatorStatus.text = "点击按钮开始 ValueAnimator"
        binding.tvAnimatorSetStatus.text = "点击按钮开始 AnimatorSet"
    }
    
    private fun cancelAnimator(view: View) {
        view.animate().cancel()
        animators.removeAll { animator ->
            if (animator is ObjectAnimator) {
                animator.target == view
            } else if (animator is AnimatorSet) {
                animator.childAnimations.any { (it as? ObjectAnimator)?.target == view }
            } else {
                false
            }
        }
    }
    
    private fun cancelAllAnimators() {
        animators.forEach { it.cancel() }
        animators.clear()
        binding.viewAlphaAnim.animate().cancel()
        binding.viewTranslationAnim.animate().cancel()
        binding.viewScaleAnim.animate().cancel()
        binding.viewRotationAnim.animate().cancel()
        binding.viewValueAnimator.animate().cancel()
        binding.viewAnimatorSet.animate().cancel()
    }
}

