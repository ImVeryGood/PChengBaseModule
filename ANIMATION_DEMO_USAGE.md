# TransitionManager 动画演示使用说明

## 🎯 功能概述

这是一个完整的 `TransitionManager.beginDelayedTransition()` 动画演示页面，展示了各种常用的布局动画效果。

## 📱 页面结构

### 动画演示页面 (AnimationDemoActivity)
- **入口**：首页点击"动画演示"卡片
- **功能**：展示 5 种不同类型的布局动画效果
- **特性**：每个动画都有详细说明和实时状态显示

## 🎨 动画类型演示

### 1. 展开/收缩动画
**技术实现**：
```kotlin
TransitionManager.beginDelayedTransition(
    container,
    ChangeBounds().apply {
        duration = 500
        interpolator = AccelerateDecelerateInterpolator()
    }
)
```

**效果**：
- ✅ 平滑的展开收缩效果
- ✅ 使用 `ChangeBounds` 过渡
- ✅ 支持 `AccelerateDecelerateInterpolator` 插值器
- ✅ 实时状态显示

### 2. 显示/隐藏动画
**技术实现**：
```kotlin
TransitionManager.beginDelayedTransition(
    container,
    Fade().apply {
        duration = 300
        interpolator = OvershootInterpolator()
    }
)
```

**效果**：
- ✅ 淡入淡出效果
- ✅ 使用 `Fade` 过渡
- ✅ 支持 `OvershootInterpolator` 插值器
- ✅ 平滑的可见性变化

### 3. 列表展开动画
**技术实现**：
```kotlin
TransitionManager.beginDelayedTransition(
    container,
    TransitionSet().apply {
        addTransition(Slide().apply {
            slideEdge = Gravity.TOP
        })
        addTransition(ChangeBounds())
        duration = 400
        interpolator = AccelerateDecelerateInterpolator()
    }
)
```

**效果**：
- ✅ 从顶部滑入的列表项
- ✅ 使用 `Slide` + `ChangeBounds` 组合
- ✅ 支持多个过渡效果组合
- ✅ 平滑的列表展开收缩

### 4. 重新排列动画
**技术实现**：
```kotlin
TransitionManager.beginDelayedTransition(
    container,
    TransitionSet().apply {
        addTransition(ChangeBounds())
        addTransition(ChangeTransform())
        duration = 600
        interpolator = OvershootInterpolator()
    }
)
```

**效果**：
- ✅ 项目位置交换动画
- ✅ 使用 `ChangeBounds` + `ChangeTransform`
- ✅ 支持权重变化动画
- ✅ 平滑的位置重新排列

### 5. 颜色变化动画
**技术实现**：
```kotlin
TransitionManager.beginDelayedTransition(
    container,
    TransitionSet().apply {
        addTransition(ChangeBounds())
        addTransition(ChangeClipBounds())
        duration = 350
        interpolator = AccelerateDecelerateInterpolator()
    }
)
```

**效果**：
- ✅ 颜色和尺寸同时变化
- ✅ 使用 `ChangeBounds` + `ChangeClipBounds`
- ✅ 随机颜色和尺寸生成
- ✅ 平滑的属性变化

## 🛠️ 技术特性

### 1. 过渡类型支持
- **ChangeBounds**：位置和尺寸变化
- **Fade**：透明度变化
- **Slide**：滑动效果
- **ChangeTransform**：变换效果
- **ChangeClipBounds**：裁剪区域变化
- **TransitionSet**：多个过渡组合

### 2. 插值器支持
- **AccelerateDecelerateInterpolator**：先加速后减速
- **OvershootInterpolator**：超调效果
- **LinearInterpolator**：线性插值
- **BounceInterpolator**：弹跳效果

### 3. 动画配置
- **duration**：动画持续时间
- **interpolator**：插值器类型
- **startDelay**：延迟开始时间
- **fillBefore/fillAfter**：填充模式

## 📱 使用方法

### 1. 基本使用步骤
1. **启动应用**：点击首页"动画演示"卡片
2. **选择动画**：点击对应的按钮
3. **观察效果**：查看动画执行过程
4. **查看状态**：观察状态文字变化
5. **重置动画**：点击"重置所有动画"按钮

### 2. 交互说明
- **展开按钮**：切换内容区域的显示/隐藏
- **隐藏卡片按钮**：切换卡片的可见性
- **展开列表按钮**：切换列表项的显示
- **重新排列按钮**：交换两个项目的位置
- **改变颜色按钮**：随机改变颜色和尺寸
- **重置按钮**：恢复所有动画到初始状态

## 🔧 代码示例

### 基本用法
```kotlin
// 1. 开始延迟过渡
TransitionManager.beginDelayedTransition(
    container,
    ChangeBounds().apply {
        duration = 500
        interpolator = AccelerateDecelerateInterpolator()
    }
)

// 2. 修改布局属性
view.visibility = View.VISIBLE
view.layoutParams.width = newWidth

// 3. 动画自动执行
```

### 组合过渡
```kotlin
TransitionManager.beginDelayedTransition(
    container,
    TransitionSet().apply {
        addTransition(ChangeBounds())
        addTransition(Fade())
        duration = 400
        interpolator = OvershootInterpolator()
    }
)
```

### 自定义插值器
```kotlin
TransitionManager.beginDelayedTransition(
    container,
    ChangeBounds().apply {
        duration = 300
        interpolator = OvershootInterpolator(1.5f) // 超调系数
    }
)
```

## 🎯 最佳实践

### 1. 性能优化
- 合理设置动画持续时间（通常 200-600ms）
- 避免在动画过程中频繁修改布局
- 使用合适的插值器类型

### 2. 用户体验
- 提供清晰的状态反馈
- 保持动画的一致性
- 支持动画的取消和重置

### 3. 代码组织
- 将动画逻辑封装在独立方法中
- 使用常量定义动画参数
- 添加详细的注释说明

## 📁 文件结构

```
app/src/main/java/com/sun/pclibrary/ui/
└── AnimationDemoActivity.kt          # 动画演示 Activity

app/src/main/res/layout/
└── activity_animation_demo.xml       # 动画演示布局

app/src/main/AndroidManifest.xml
└── AnimationDemoActivity 注册        # Activity 注册
```

## 🚀 扩展建议

### 1. 添加更多动画类型
- 旋转动画
- 缩放动画
- 路径动画
- 自定义过渡效果

### 2. 增强交互体验
- 手势控制动画
- 动画预览功能
- 参数调节界面

### 3. 性能监控
- 动画性能统计
- 帧率监控
- 内存使用监控

## 📝 总结

这个动画演示页面完整展示了 `TransitionManager.beginDelayedTransition()` 的各种用法，包括：

- ✅ **5 种动画类型**：展开、隐藏、列表、重排、颜色
- ✅ **多种过渡效果**：ChangeBounds、Fade、Slide 等
- ✅ **插值器支持**：AccelerateDecelerate、Overshoot 等
- ✅ **组合过渡**：TransitionSet 实现复杂动画
- ✅ **实时反馈**：状态显示和用户交互
- ✅ **代码示例**：完整可运行的代码实现

这是一个学习和实践 Android 布局动画的绝佳示例！🎉



