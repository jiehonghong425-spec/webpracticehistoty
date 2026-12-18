# 个人博客综合实验（personal-blog）

基于原生 Servlet + Vue3 选项式 API 的简易个人博客系统，实现用户登录、博客首页文章列表、发布文章和退出登录。

## 技术栈

- 前端：HTML、CSS、JavaScript、Vue3（CDN 本地引入，选项式 API）、Axios（CDN 本地引入）
- 后端：Servlet、HttpSession、Filter、JDBC、Druid 连接池
- 数据库：MySQL
- 不使用 Vue Vite、SpringBoot、Mybatis-Plus 等框架

## 目录结构

```
personal-blog
├─ lib/                         # 编译/运行依赖 jar（Druid、MySQL 驱动、Servlet API 等）
├─ database/init.sql            # 数据库初始化脚本（建库、建表、测试数据）
├─ src/main
│  ├─ java/com/jiehiong/blog
│  │  ├─ entity/                # User、Article 实体类
│  │  ├─ util/                  # DruidUtils 连接池、JsonUtils、Constants
│  │  ├─ dao/                   # BaseDao、RowMapper、UserDao、ArticleDao
│  │  ├─ service/               # LoginService、ArticleService 业务层
│  │  ├─ servlet/               # LoginServlet、ArticleServlet、LogoutServlet、CurrentUserServlet
│  │  └─ filter/                # CharacterEncodingFilter、LoginCheckFilter
│  ├─ resources/druid.properties# Druid 连接池配置
│  └─ webapp/                   # 前端页面与静态资源
│     ├─ login.html             # 登录页（默认首页）
│     ├─ blog.html              # 博客首页（文章列表）
│     ├─ publish.html           # 发布文章页
│     ├─ css/style.css
│     └─ js/lib/                # vue.global.prod.js、axios.min.js
├─ build.ps1                    # 命令行构建脚本（无需 Maven）
└─ pom.xml                      # Maven 配置（IDEA 可直接识别）
```

## 运行方式

### 一、准备数据库

1. 确认 MySQL 服务已启动（端口 3306）；
2. 执行初始化脚本（已自动建好库、表和测试数据）：

```powershell
& "C:\Program Files\MySQL\MySQL Server 9.3\bin\mysql.exe" -uroot -p -e "source D:/webpracticehistoty/lab10/personal-blog/database/init.sql"
```

3. 如本机 MySQL 密码不同，修改 `src/main/resources/druid.properties` 中的 `password`。

### 二、方式 A：IDEA 运行（推荐）

1. 用 IDEA 打开本项目根目录，识别为 Maven 工程后等待依赖导入；
2. 配置 Tomcat（本地 Tomcat 10.1）：Run → Edit Configurations → 添加 Tomcat Server Local；
3. Deployment 中添加本项目（exploded），Application context 设为 `/personal-blog`；
4. 启动后访问 `http://localhost:8080/personal-blog/login.html`。

### 三、方式 B：命令行构建 + Tomcat 部署

1. 执行构建脚本，产物在 `target/personal-blog`：

```powershell
& "D:\webpracticehistoty\lab10\personal-blog\build.ps1"
```

2. 把 `target/personal-blog` 整个目录复制到 Tomcat 的 `webapps/personal-blog`；
3. 启动 Tomcat，访问 `http://localhost:8080/personal-blog/login.html`。

## 测试账号

| 用户名 | 密码 |
|---|---|
| admin | 123456 |
| jiehiong | 123456 |

## 接口说明

| 方法 | 路径 | 功能 | 是否需要登录 |
|---|---|---|---|
| POST | /api/login | 用户登录，创建 Session | 否 |
| GET | /api/articles | 查询文章列表 | 是 |
| POST | /api/newarticle | 发布文章 | 是 |
| POST | /api/logout | 退出登录，销毁 Session | 否 |
| GET | /api/current-user | 获取当前登录用户名 | 否 |

> 说明：教学场景下密码为明文存储，实际项目应使用安全的哈希算法加密。
