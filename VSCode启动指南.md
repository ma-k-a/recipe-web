# 使用 VSCode 启动项目

## 前置准备

### 1. 安装必要的 VSCode 扩展

打开 VSCode，安装以下扩展：

**Java 相关（必需）**：
- `Extension Pack for Java` (Microsoft) - 这是一个扩展包，包含了：
  - Language Support for Java
  - Debugger for Java
  - Test Runner for Java
  - Maven for Java
  - Project Manager for Java

**Spring Boot 相关（推荐）**：
- `Spring Boot Extension Pack` (VMware) - 包含：
  - Spring Boot Tools
  - Spring Initializr Java Support
  - Spring Boot Dashboard

**Vue 相关（前端需要）**：
- `Vue - Official` (Vue)
- `ESLint` (Microsoft)

### 2. 确保安装了 JDK 17

检查 Java 版本：
```bash
java -version
```

应该显示 Java 17 或更高版本。如果没有，下载安装：
- Oracle JDK: https://www.oracle.com/java/technologies/downloads/
- OpenJDK: https://adoptium.net/

## 启动后端（Spring Boot）

### 方法 1: 使用 Spring Boot Dashboard（最简单）

1. 安装 `Spring Boot Extension Pack` 扩展后
2. 左侧会出现 Spring Boot Dashboard 图标（一个小叶子）
3. 点击打开，会看到 `backend` 项目
4. 点击项目旁边的 ▶️ 运行按钮
5. 等待启动完成

### 方法 2: 使用 Run and Debug

1. 打开 `backend/src/main/java/com/recipeapp/RecipeApplication.java`
2. 按 `F5` 或点击左侧的 Run and Debug 图标
3. 选择 "Spring Boot - RecipeApplication"
4. 等待启动完成

### 方法 3: 使用 Maven 命令

1. 打开 VSCode 终端（Ctrl + `）
2. 运行命令：
```bash
cd backend
mvn spring-boot:run
```

### 方法 4: 使用启动脚本

```bash
cd backend
run.bat
```

## 启动前端（Vue）

### 方法 1: 使用 VSCode 终端

1. 打开新终端（Ctrl + Shift + `）
2. 运行命令：
```bash
cd frontend
npm install
npm run dev
```

### 方法 2: 使用 NPM Scripts

1. 打开 `frontend/package.json`
2. 在 VSCode 左侧的 NPM Scripts 面板中
3. 找到 `dev` 脚本
4. 点击运行按钮

## 验证启动成功

### 后端验证

终端应该显示：
```
Started RecipeApplication in X.XXX seconds (process running for X.XXX)
```

浏览器访问：http://localhost:8080/api/recipes

### 前端验证

终端应该显示：
```
VITE v5.x.x  ready in XXX ms
➜  Local:   http://localhost:5173/
```

浏览器访问：http://localhost:5173

## 常见问题

### Q1: VSCode 提示 "Java runtime could not be located"

**解决方案**：
1. 按 `Ctrl + Shift + P` 打开命令面板
2. 输入 "Java: Configure Java Runtime"
3. 设置 JDK 17 的路径

### Q2: Maven 依赖下载很慢

**解决方案**：配置国内镜像

创建或编辑 `C:\Users\你的用户名\.m2\settings.xml`：

```xml
<settings>
  <mirrors>
    <mirror>
      <id>aliyun</id>
      <mirrorOf>central</mirrorOf>
      <name>Aliyun Maven</name>
      <url>https://maven.aliyun.com/repository/public</url>
    </mirror>
  </mirrors>
</settings>
```

### Q3: 后端启动失败，提示数据库连接错误

**检查**：
```bash
# 确认 Docker 容器运行
docker ps

# 应该看到 enmotech/opengauss:latest 容器
```

### Q4: 端口被占用

**后端端口冲突（8080）**：
修改 `backend/src/main/resources/application.properties`：
```properties
server.port=8081
```

**前端端口冲突（5173）**：
修改 `frontend/vite.config.js`：
```javascript
server: {
  port: 5174,
  // ...
}
```

## 调试技巧

### 后端调试

1. 在代码中设置断点（点击行号左侧）
2. 按 `F5` 以调试模式启动
3. 发送 API 请求，程序会在断点处暂停
4. 使用调试工具栏查看变量、单步执行等

### 前端调试

1. 在浏览器中按 `F12` 打开开发者工具
2. 在 Sources 标签中找到 Vue 组件
3. 设置断点
4. 或者在代码中使用 `console.log()` 输出调试信息

## 推荐的 VSCode 工作区布局

1. **左侧**: 文件浏览器 + Spring Boot Dashboard
2. **中间**: 代码编辑器
3. **下方**: 终端（分屏显示后端和前端日志）
4. **右侧**: 调试面板（需要时）

## 快捷键

- `Ctrl + `` - 打开/关闭终端
- `Ctrl + Shift + `` - 新建终端
- `F5` - 启动调试
- `Ctrl + C` - 停止运行的程序（在终端中）
- `Ctrl + P` - 快速打开文件
- `Ctrl + Shift + P` - 命令面板

## 项目结构在 VSCode 中

```
workspace/
├── backend/                    # 后端项目
│   ├── .vscode/
│   │   ├── launch.json        # 调试配置
│   │   └── settings.json      # 项目设置
│   ├── src/
│   │   └── main/
│   │       ├── java/          # Java 源代码
│   │       └── resources/     # 配置文件
│   ├── pom.xml                # Maven 配置
│   └── run.bat                # 启动脚本
│
└── frontend/                   # 前端项目
    ├── src/
    │   ├── views/             # 页面组件
    │   ├── components/        # 公共组件
    │   ├── router/            # 路由
    │   └── stores/            # 状态管理
    ├── package.json
    └── vite.config.js
```

## 开发流程建议

1. **启动顺序**：先启动后端，再启动前端
2. **代码修改**：
   - 后端修改后需要重启（或使用 Spring Boot DevTools 热重载）
   - 前端修改后 Vite 会自动热更新
3. **查看日志**：保持终端可见，随时查看错误信息
4. **API 测试**：可以使用 REST Client 扩展或 Postman 测试 API

## 生产力提升

安装这些扩展可以提高开发效率：

- `REST Client` - 在 VSCode 中测试 API
- `GitLens` - 增强的 Git 功能
- `Error Lens` - 行内显示错误
- `Auto Rename Tag` - 自动重命名配对标签
- `Path Intellisense` - 路径自动补全
- `Chinese (Simplified)` - 中文语言包
