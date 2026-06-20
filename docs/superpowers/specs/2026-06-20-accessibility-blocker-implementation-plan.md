# 无障碍增强版短视频拦截器实现计划

## 技术选择

- 使用原生 Android Java 项目，降低构建复杂度。
- 使用 Gradle Android Application 插件。
- 使用 `SharedPreferences` 保存开关和最近拦截记录。
- 使用 JVM 单元测试覆盖可独立测试的拦截判断逻辑。
- UI 使用原生 View 代码实现，避免引入额外依赖。

## 实现步骤

1. 创建 Android 项目骨架。
2. 先写 `BlockerPolicy` 的单元测试，验证启用状态、目标包名、非目标包名、本应用包名和冷却时间。
3. 运行测试，确认因缺少实现而失败。
4. 实现 `BlockerPolicy`，让测试通过。
5. 实现设置存储 `BlockerSettings`。
6. 实现首页 `MainActivity`，提供总开关和权限入口。
7. 实现拦截提示页 `BlockedActivity`。
8. 实现无障碍服务 `BlockAccessibilityService`。
9. 添加无障碍服务配置 XML 和 Manifest 声明。
10. 添加 OPPO 设置指引文案。
11. 运行可用的单元测试和构建检查。

## 验收标准

- 首页可以开启和关闭拦截。
- 未开启无障碍服务时，首页能引导用户去系统设置。
- 开启拦截后，抖音包名 `com.ss.android.ugc.aweme` 会被识别为需要拦截。
- 开启拦截后，快手包名 `com.smile.gifmaker` 会被识别为需要拦截。
- 关闭拦截后，目标应用不被拦截。
- 本应用自己的页面不会被拦截。
- 短时间重复触发时会被冷却限制，避免无限弹页。
