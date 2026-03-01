# TinyURL

一个基于 Spring Boot + Vue 的短链接生成系统。

## 项目结构

```
TinyURL/
├── TinyURL-backend/     # Spring Boot 后端
├── TinyURL-frontend/    # Vue 3 前端
└── sql/                 # 数据库初始化脚本
```

## 技术栈

### 后端
- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL
- Redis（缓存）
- Lombok

### 前端
- Vue 3
- Vite
- TailwindCSS
- Axios

## 核心功能

- 长链接转短链接（Base62 编码）
- 短链接重定向
- 访问统计（访问次数、访问日志）
- Redis 缓存加速
- 链接过期时间管理
- 请求限流（20 次/分钟）

## 快速开始

### 环境要求
- JDK 17
- MySQL 8.0+
- Redis 7.0+
- Node.js 18+

### 1. 初始化数据库

```bash
mysql -u root -p < sql/init.sql
```

### 2. 启动后端

```bash
cd TinyURL-backend
mvn spring-boot:run
```

### 3. 启动前端

```bash
cd TinyURL-frontend
npm install
npm run dev
```

## API 端点

| 端点 | 方法 | 说明 |
|------|------|------|
| `/api/url/shorten` | POST | 生成短链接 |
| `/api/url/{shortCode}` | GET | 重定向到原始 URL |
| `/api/url/{shortCode}/stats` | GET | 获取统计信息 |
| `/api/url/{shortCode}/logs` | GET | 获取访问日志 |
| `/api/url/history` | GET | 获取所有历史记录 |

## 配置说明

编辑 `TinyURL-backend/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/tinyurl
    username: root
    password: your_password
  redis:
    host: localhost
    port: 6379

app:
  base-url: http://localhost:8080
  rate-limit:
    requests-per-minute: 20
```
