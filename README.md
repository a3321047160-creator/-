# SecurityPatchSimulator（测试工程）

本工程包含：
- `app`：自建测试应用，显示 `Build.VERSION.SECURITY_PATCH` 和 `SystemProperties.get(...)` 的读取结果。
- `hook`：LSPosed/Xposed API 兼容模块，仅对包名 `com.example.patchtest` 拦截 `ro.build.version.security_patch`，演示值固定为 `2025-01-01`。
- GitHub Actions：云端编译两个 Debug APK。

## GitHub Actions 云端编译（手机可操作）

1. 在 GitHub 新建一个空仓库。
2. 上传本 ZIP 解压后的全部文件（包括 `.github` 隐藏目录）。
3. 打开仓库的 **Actions** 页面。
4. 选择 **Build Android APKs**，点击 **Run workflow**。
5. 构建完成后打开该次运行，在 Artifacts 下载 `security-patch-test-apks`。

## 安装与测试

1. 安装 `app-debug.apk`（测试应用）。
2. 安装 `hook-debug.apk`（LSPosed 模块）。
3. 在 LSPosed 中启用模块，并将作用域仅勾选 `补丁日期测试`（包名 `com.example.patchtest`）。
4. 强制停止并重新打开测试应用，观察两个读取结果。

## 限制与安全说明

- 这是最小化概念验证，不是通用系统属性伪装工具。
- Hook 只针对本工程的测试包名，不针对任意第三方应用。
- 此版本仅拦截 `SystemProperties.get(String)` 的指定属性读取；`Build.VERSION.SECURITY_PATCH` 是系统构建时字段，不保证同步变化。
- 不修改系统真实安全补丁级别，不修改全局属性，也不伪造硬件证明、远程证明或 Play Integrity。
- Xposed/LSPosed 对系统 API 的访问受 Android 版本和框架实现影响；如未生效，请提供 LSPosed 日志及测试应用显示结果。
- GitHub Actions 生成的是 Debug APK，安装时可能需要允许该来源安装应用。
