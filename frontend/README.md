# 食谱通关系统 - 前端

基于 Vue 3 + Vite 的食谱管理系统前端应用。

## 功能特性

- 🔐 用户登录/注册
- 📚 浏览食谱列表
- 📖 查看食谱详情和制作步骤
- ✅ 完成食谱挑战，上传成品图片获得积分
- ➕ 上传新食谱分享给其他用户
- 🏆 积分成长系统和等级机制
- 👤 个人中心查看统计数据

## 等级系统

- **Novice (新手)**: 0-99 积分
- **Apprentice (学徒)**: 100-499 积分
- **Chef (厨师)**: 500-999 积分
- **Master Chef (大师)**: 1000+ 积分

## 技术栈

- Vue 3 (Composition API)
- Vue Router 4
- Pinia (状态管理)
- Axios (HTTP 请求)
- Vite (构建工具)

## 安装和运行

### 1. 安装依赖

```bash
cd frontend
npm install
```

### 2. 启动开发服务器

```bash
npm run dev
```

应用将在 http://localhost:5173 启动

### 3. 构建生产版本

```bash
npm run build
```

## 项目结构

```
frontend/
├── src/
│   ├── api/              # API 接口
│   ├── components/       # 公共组件
│   ├── router/           # 路由配置
│   ├── stores/           # Pinia 状态管理
│   ├── views/            # 页面组件
│   ├── App.vue           # 根组件
│   ├── main.js           # 入口文件
│   └── style.css         # 全局样式
├── index.html
├── vite.config.js
└── package.json
```

## API 接口

后端 API 地址配置在 `vite.config.js` 中，默认代理到 `http://localhost:8080`

### 用户相关
- POST `/api/users/login` - 用户登录
- POST `/api/users/register` - 用户注册
- GET `/api/users/:id` - 获取用户信息

### 食谱相关
- GET `/api/recipes` - 获取所有食谱
- POST `/api/recipes` - 创建新食谱
- POST `/api/recipes/:id/complete` - 完成食谱挑战

## 注意事项

1. 确保后端服务已启动在 8080 端口
2. 图片上传功能目前使用 URL 输入，实际项目中可集成文件上传服务
3. 密码存储未加密，生产环境需要使用加密方案
