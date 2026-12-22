# 液态玻璃底栏（Liquid Glass Bar）

酷狗概念版（`com.kugou.android.lite`）模块中的液态玻璃底栏实现，基于 Android 12+（API 31+）的 `RuntimeShader`、`RenderEffect` 和 `RenderNode`。

## 目录

```
src/com/kggn/mod/ext/
├── GlassBar.java          # 底栏 Drawable：捕获背景、AGSL 折射/模糊、边缘高光与缓存
├── GlassAgsl.java         # RuntimeShader / AGSL 着色器（透镜折射、高光、模糊混合）
├── GlassCfg.java          # 8 项可调参数（SharedPreferences 键 gl3_0 ~ gl3_7）
├── GlassHdr.java          # 关闭宿主 Window 颜色变换，避免广色域偏移
├── GlassMip.java          # 多级模糊纹理采样绑定
├── GlassPage.java         # 宿主页面状态（免费听入口是否显示）
├── GlassSel.java          # 圆角路径、边框高光、文字/按钮可见性判断
├── GlassUi.java           # 自动判断底栏图标/文字明暗
├── GlassInstall.java      # 给宿主 View 安装/清理 GlassBar 背景
├── GlassAllHook.java      # Hook 宿主通用效果入口 ij.b.b
├── GlassLayoutHook.java   # Hook 底栏布局参数
├── GlassQ1Hook.java       # Hook 底栏创建/刷新入口 t1、m0
├── GlassBarHook.java      # Hook 旧版底栏入口 m0 与 setBackgroundColor
├── LiquidGlassHook.java   # Hook 宿主液态玻璃能力判断 ij.b.e
├── GlassHooks.java        # 模块安装入口（含其他模块功能的调用，按需保留玻璃相关行）
├── BarScan.java           # 遍历底栏子 View，清理宿主自带的高斯遮罩节点
├── G2Outline.java         # 胶囊轮廓裁剪
└── Honor.java             # 荣耀设备判断（当前恒为 false）
```

## 接入说明

1. Android 12（API 31）及以上生效；渲染核心使用 `android.graphics.RuntimeShader`。
2. 代码来自模块 v85，包名保持 `com.kggn.mod.ext`，便于直接合并到模块工程。
3. 依赖模块自带的 Xposed 兼容层 `com.kggn.mod.xp.compat.*`。
4. `GlassCfg` 使用模块的 `AutoClaim.appCtx` 与 `AutoClaim.prefs(Context)` 读写配置。
5. `GlassUi`、`GlassHdr` 使用 `DarkState.hostText()` / `DarkState.top` 判断宿主深色状态。
6. `GlassBarHook` 会把需要隐藏的视图加入 `NoFreeAnim.TARGETS`，独立使用时替换为自有弱引用集合即可。
7. `GlassHooks.install` 同时安装模块其他功能（顶部模糊、自动领取等）；只接入液态玻璃底栏时保留：
   - `youngnavbar.g0#t1` -> `GlassQ1Hook`
   - `youngnavbar.g0#m0(View)` -> `GlassQ1Hook`
   - `GlassAllHook.install(loadPackageParam)`
   - `GlassBarHook.install(loadPackageParam)`
   - `LiquidGlassHook.install(loadPackageParam)`

## 调参

`GlassCfg` 的 8 项参数按索引保存在 `gl3_0` ~ `gl3_7`：

| 索引 | 含义 |
| --- | --- |
| 0 | 折射高度 / 玻璃厚度 |
| 1 | 折射位移 |
| 2 | 背景模糊强度 |
| 3 | 填充混合强度 |
| 4 | 内层着色强度 |
| 5 | 边缘环强度 |
| 6 | 材质/高光缩放 |
| 7 | 明暗色调调整（-1 ~ 1） |

## 兼容性提示

宿主类名（`com.kugou.android.app.additionalui.youngnavbar.g0`、`ij.b`、`nl.i`、`d10.d` 等）为酷狗概念版混淆后的名称，随宿主版本升级可能变化。