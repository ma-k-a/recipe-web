# 食谱通关系统 - 后端

基于 Spring Boot 3 + OpenGauss 的食谱管理系统后端服务。

## 技术栈

- Java 17
- Spring Boot 3.2.1
- Spring Data JPA
- OpenGauss (通过 PostgreSQL 驱动)
- Lombok

## 数据库配置

### OpenGauss Docker 环境

项目使用 Docker 部署的 OpenGauss 数据库：

```
容器: enmotech/opengauss:latest
端口: 5432
用户名: gaussdb
密码: OpenGauss@123
数据库: postgres
```

### 确认 Docker 容器运行

```bash
docker ps
```

应该看到 `enmotech/opengauss:latest` 容器正在运行。

## 启动后端服务

### 1. 进入后端目录

```bash
cd backend
```

### 2. 使用 Maven 编译和运行

```bash
# Windows
mvnw.cmd clean install
mvnw.cmd spring-boot:run

# 或者直接运行
mvnw.cmd spring-boot:run
```

后端服务将在 http://localhost:8080 启动。

### 3. 验证服务

访问以下 URL 测试：
- http://localhost:8080/api/recipes - 获取所有食谱

## API 接口文档

### 用户相关

**登录**
```
POST /api/users/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}
```

**注册**
```
POST /api/users/register
Content-Type: application/json

{
  "username": "newuser",
  "password": "password123"
}
```

**获取用户信息**
```
GET /api/users/{id}
```

### 食谱相关

**获取所有食谱**
```
GET /api/recipes
```

**创建食谱**
```
POST /api/recipes
Content-Type: application/json

{
  "name": "宫保鸡丁",
  "description": "经典川菜",
  "steps": "1. 准备食材\n2. 切块腌制\n3. 炒制",
  "pointsReward": 20,
  "creatorId": 1
}
```

**完成食谱挑战**
```
POST /api/recipes/{id}/complete
Content-Type: application/json

{
  "userId": 1,
  "imageUrl": "https://example.com/image.jpg"
}
```

## 数据库表结构

系统会自动创建以下表：

- `app_user` - 用户表
- `recipe` - 食谱表
- `recipe_completion` - 食谱完成记录表
- `achievement` - 成就表
- `user_achievement` - 用户成就关联表

## 游戏化机制

### 等级系统

- **Novice (新手)**: 0-99 积分
- **Apprentice (学徒)**: 100-499 积分
- **Chef (厨师)**: 500-999 积分
- **Master Chef (大师)**: 1000+ 积分

### 积分获取方式

1. 完成食谱挑战 - 获得食谱设定的积分奖励
2. 上传新食谱 - 其他用户完成时也能获得积分

## 常见问题

### 1. 数据库连接失败

确保 OpenGauss Docker 容器正在运行：
```bash
docker ps
```

如果容器未运行，启动容器：
```bash
docker start <container_id>
```

### 2. 端口冲突

如果 8080 端口被占用，可以在 `application.properties` 中修改：
```properties
server.port=8081
```

### 3. 查看数据库内容

连接到 OpenGauss 容器：
```bash
docker exec -it <container_id> bash
gsql -d postgres -U gaussdb -W
```

然后执行 SQL 查询：
```sql
\dt                          -- 查看所有表
SELECT * FROM app_user;      -- 查看用户
SELECT * FROM recipe;        -- 查看食谱
```

## 开发注意事项

1. `spring.jpa.hibernate.ddl-auto=update` 会自动创建和更新表结构
2. OpenGauss 兼容 PostgreSQL 协议，使用 PostgreSQL 驱动
3. 密码存储未加密，生产环境需要使用 BCrypt 等加密方案
4. CORS 已配置为允许所有来源，生产环境需要限制
