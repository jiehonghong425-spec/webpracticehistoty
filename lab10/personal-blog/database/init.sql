-- ============================================================
-- 个人博客综合实验 数据库初始化脚本
-- 字符集统一 utf8mb4，可直接用 mysql 执行
-- 教学用途：密码明文存储，实际项目应使用哈希加密
-- ============================================================

DROP DATABASE IF EXISTS blog;
CREATE DATABASE blog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE blog;

-- ---------------------------- 用户表 ----------------------------
CREATE TABLE `user` (
    id       INT AUTO_INCREMENT PRIMARY KEY COMMENT '用户主键',
    username VARCHAR(50)  NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码（明文，仅教学）'
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT '用户表';

-- ---------------------------- 文章表 ----------------------------
CREATE TABLE article (
    id          INT AUTO_INCREMENT PRIMARY KEY COMMENT '文章主键',
    user_id     INT          NOT NULL COMMENT '作者id，关联 user.id',
    title       VARCHAR(200) NOT NULL COMMENT '文章标题',
    content     TEXT         NOT NULL COMMENT '文章正文',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    INDEX idx_article_user (user_id),
    CONSTRAINT fk_article_user FOREIGN KEY (user_id) REFERENCES `user` (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT '文章表';

-- ---------------------------- 测试用户（至少两个） ----------------------------
INSERT INTO `user` (username, password) VALUES
    ('admin',    '123456'),
    ('jiehiong', '123456');

-- ---------------------------- 初始文章（若干篇） ----------------------------
INSERT INTO article (user_id, title, content, create_time) VALUES
    (1, '欢迎使用个人博客系统',
     '这是一个使用 HTML、CSS、JavaScript、Vue3、Axios、Servlet、JDBC、Druid 连接池和 MySQL 实现的简易个人博客。支持用户登录、文章列表展示、发布博客和退出登录。',
     '2026-11-02 09:00:00'),
    (1, 'Servlet 处理请求的基本流程',
     '前端通过 Axios 把请求发给 Servlet，Servlet 读取请求参数，调用 Service 处理业务，再由 DAO 通过 PreparedStatement 操作数据库，最后把结果以 JSON 格式返回给前端。',
     '2026-11-05 14:30:00'),
    (2, 'Vue3 选项式 API 学习笔记',
     '选项式 API 用 data 返回响应式数据，用 methods 存放方法，用 mounted 处理挂载后的逻辑，配合 v-model 双向绑定、v-for 渲染列表、v-if 控制显示，结构清晰适合入门。',
     '2026-11-08 20:10:00'),
    (2, 'Filter 与 Session 登录校验',
     'LoginCheckFilter 在请求到达 Servlet 之前先通过 getSession(false) 检查登录状态，未登录直接返回 401 并拦截，已登录才调用 chain.doFilter 放行，从而保护需要登录的接口。',
     '2026-11-10 16:45:00');
