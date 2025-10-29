# PCheng 工具库首页使用说明

## 🎯 功能概述

这是一个工具库的首页入口，提供了各种开发工具的展示和访问入口。

## 📱 界面结构

### 首页 (HomeActivity)
- **启动页面**：应用启动时首先显示的页面
- **工具卡片**：以卡片形式展示各种工具
- **导航功能**：点击卡片可以进入对应的工具页面

### 文章列表 (MainActivity)
- **子页面**：从首页点击"文章列表"卡片进入
- **返回功能**：支持通过返回按钮回到首页
- **文章展示**：展示文章列表，支持点击查看详情

## 🛠️ 已实现的工具

### 1. 网络请求工具（文章列表演示）
- **功能**：网络请求功能的完整演示，包括文章列表获取
- **入口**：首页点击"网络请求"卡片
- **特性**：
  - 使用 Retrofit + OkHttp 进行网络请求
  - 使用 `BaseState` 进行状态管理
  - 支持加载、成功、错误、空数据状态
  - 使用 `handleState()` 简化状态处理
  - 支持分页加载和错误重试
  - 支持点击查看文章详情

### 2. 其他工具（待实现）
- **网络请求工具**：其他网络请求相关的工具集合
- **图片处理工具**：图片处理相关的工具集合
- **数据存储工具**：数据存储相关的工具集合
- **加密解密工具**：加密解密相关的工具集合
- **设备信息工具**：设备信息获取相关的工具集合

## 🚀 如何添加新工具

### 1. 创建工具页面
```kotlin
// 创建新的 Activity 或 Fragment
class NewToolActivity : AppCompatActivity() {
    // 实现工具功能
}
```

### 2. 在首页添加入口
```kotlin
// 在 HomeActivity.kt 中添加点击事件
binding.cardNewTool.setOnClickListener {
    startActivity(Intent(this, NewToolActivity::class.java))
}
```

### 3. 更新布局
```xml
<!-- 在 activity_home.xml 中添加新的卡片 -->
<androidx.cardview.widget.CardView
    android:id="@+id/card_new_tool"
    android:layout_width="0dp"
    android:layout_height="120dp"
    android:layout_weight="1"
    app:cardCornerRadius="12dp"
    app:cardElevation="4dp">
    <!-- 卡片内容 -->
</androidx.cardview.widget.CardView>
```

## 📁 文件结构

```
app/src/main/java/com/sun/pclibrary/ui/
├── HomeActivity.kt              # 首页 Activity
├── MainActivity.kt              # 文章列表 Activity
└── ArticleDetailFragment.kt     # 文章详情 Fragment

app/src/main/res/layout/
├── activity_home.xml            # 首页布局
├── activity_main.xml            # 文章列表布局
└── fragment_article_detail.xml  # 文章详情布局

app/src/main/res/drawable/
├── ic_article.xml               # 文章图标
├── ic_network.xml               # 网络图标
├── ic_image.xml                 # 图片图标
├── ic_storage.xml               # 存储图标
├── ic_crypto.xml                # 加密图标
└── ic_device.xml                # 设备图标
```

## 🎨 设计特点

### 1. 卡片式设计
- 使用 `CardView` 创建现代化的卡片界面
- 统一的圆角和阴影效果
- 支持点击反馈效果

### 2. 响应式布局
- 使用 `LinearLayout` 和 `weight` 实现响应式布局
- 支持不同屏幕尺寸的适配

### 3. 图标系统
- 使用 Vector Drawable 创建矢量图标
- 统一的图标风格和颜色主题

### 4. 导航体验
- 清晰的页面层级关系
- 支持返回导航
- 统一的工具栏设计

## 🔧 技术实现

### 1. 状态管理
- 使用 `BaseState` 密封类进行状态管理
- 通过 `handleState()` 扩展函数简化状态处理

### 2. 网络请求
- 使用 Retrofit 进行网络请求
- 支持自定义拦截器和错误处理

### 3. 数据绑定
- 使用 DataBinding 简化视图绑定
- 支持双向数据绑定

### 4. 生命周期管理
- 使用 `viewModels()` 代理管理 ViewModel
- 支持 Fragment 的 `viewModels()` 代理

## 📱 运行说明

1. **构建项目**：
   ```bash
   ./gradlew assembleDebug
   ```

2. **安装应用**：
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

3. **启动应用**：
   - 应用启动后会显示首页
   - 点击"文章列表"卡片进入文章列表页面
   - 点击返回按钮可以回到首页

## 🎯 扩展建议

1. **添加更多工具**：根据实际需求添加更多实用的开发工具
2. **优化UI**：可以添加动画效果和更丰富的交互
3. **添加搜索**：在首页添加搜索功能，方便快速找到需要的工具
4. **添加收藏**：允许用户收藏常用的工具
5. **添加设置**：添加应用设置页面，允许用户自定义界面和行为
