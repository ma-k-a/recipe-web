# Recipe App Backend

## 项目简介
这是一个基于 Spring Boot 的食谱应用后端，使用 openGauss 作为数据库。

## 技术栈
- Java 17
- Spring Boot 3.2.1
- Spring Data JPA
- openGauss Database

## 数据库配置
数据库连接信息已配置在 `src/main/resources/application.properties` 中：
- Host: localhost
- Port: 8888 (映射端口)
- Database: postgres
- User: gaussdb
- Password: Maka12345678!

## 如何运行
由于没有检测到本地 Maven 环境，建议通过以下方式运行：

### 方法 1: 使用 IDE (推荐)
1. 使用 IntelliJ IDEA 或 Eclipse 打开 `backend` 文件夹。
2. 等待 Maven 依赖下载完成。
3. 运行 `com.recipeapp.RecipeApplication` 类的 `main` 方法。

### 方法 2: 如果安装了 Maven
在 `backend` 目录下运行终端命令：
```bash
mvn spring-boot:run
```

## API 接口
- `GET /api/recipes`: 获取所有食谱
- `POST /api/recipes`: 创建新食谱
- `POST /api/recipes/{id}/complete`: 完成食谱（上传证明，获得积分）
- `POST /api/users/login`: 用户登录
- `POST /api/users/register`: 用户注册
