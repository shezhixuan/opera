# 国韵戏曲宣传管理系统

## 项目简介

国韵戏曲宣传管理系统是一个基于Spring Boot开发的中国戏曲文化推广平台，旨在通过现代化的Web技术传播和推广中国传统戏曲文化。系统包含用户管理、内容管理、社区互动和积分商城四大功能模块。

## 技术栈

- **后端框架**: Spring Boot 2.7.15
- **数据访问**: MyBatis 2.2.2
- **数据库**: MySQL 8.0.33
- **前端技术**: HTML5 + CSS3 + JavaScript + Bootstrap 4.6.1 + jQuery
- **模板引擎**: Thymeleaf
- **构建工具**: Maven
- **编程语言**: Java 11
- **JSON处理**: FastJSON
- **其他依赖**: Lombok, Validation, Commons-FileUpload, Commons-IO

## 系统功能

### 1. 用户系统
- 用户注册/登录
- 角色权限管理（管理员 ADMIN / 普通用户 USER）
- 个人资料管理
- 积分系统（发帖、评论获取积分，积分兑换商品）

### 2. 内容管理
- **剧种管理**: 添加、编辑、删除戏曲剧种信息（京剧、越剧、黄梅戏、豫剧、川剧）
- **名家管理**: 管理戏曲名家档案，包括生平、成就、代表作品（梅兰芳、袁雪芬、严凤英、常香玉、陈巧茹等）
- **剧目管理**: 经典剧目信息管理，包含剧目介绍、主演、演出年代、音视频等（贵妃醉酒、梁山伯与祝英台、天仙配、花木兰、白蛇传）
- **知识文章**: 戏曲知识文章发布与管理（行当角色、脸谱艺术、服饰道具等分类）

### 3. 社区互动
- **票友论坛**: 用户发帖、评论、交流戏曲文化，支持话题标签与帖子审核
- **多场景评论**: 支持对帖子、剧目、文章的评论与回复
- **收藏功能**: 用户可收藏喜欢的剧目、名家、文章
- **公告管理**: 系统公告发布与展示

### 4. 积分商城
- 商品浏览与兑换（数字权益、实体周边、演出票务）
- 积分流水记录查询
- 兑换记录管理

### 5. 戏曲问答
- 戏曲文化知识趣味问答

## 数据库设计

系统共包含 12 张数据表：

| 序号 | 表名 | 说明 |
|------|------|------|
| 1 | user | 用户账户管理表 |
| 2 | genre | 戏曲剧种管理表 |
| 3 | celebrity | 戏曲名家档案表 |
| 4 | opera | 经典剧目管理表 |
| 5 | knowledge_article | 戏曲知识文章表 |
| 6 | post | 票友论坛帖子表 |
| 7 | comment | 多场景评论表 |
| 8 | product | 积分商城商品表 |
| 9 | redemption_record | 积分兑换记录表 |
| 10 | user_favorite | 用户收藏表 |
| 11 | announcement | 系统公告表 |
| 12 | points_log | 积分流水表 |

## 项目结构

```
src/main/java/com/opera/
├── common/           # 通用类（PageResult、Result）
├── config/           # 配置类（WebConfig）
├── controller/       # 控制器层（12个Controller）
├── entity/           # 实体类（12个Entity）
├── mapper/           # 数据访问层（12个Mapper）
├── service/          # 业务逻辑层（10个Service）
└── OperaApplication.java # 主启动类

src/main/resources/
├── mapper/           # MyBatis映射文件
├── templates/        # Thymeleaf模板文件（14个页面）
├── static/           # 静态资源
│   ├── images/       # 图片资源
│   │   ├── operas/       # 剧目海报
│   │   ├── genres/       # 剧种图片
│   │   ├── celebrities/  # 名家照片
│   │   ├── articles/     # 文章封面
│   │   └── products/     # 商品图片
│   ├── audios/       # 戏曲音频
│   └── videos/       # 戏曲视频
└── application.yml   # 配置文件
```

## 环境要求

- **JDK**: 11+
- **MySQL**: 8.0+
- **Maven**: 3.6+

## 安装与部署

### 1. 数据库配置
- 创建数据库 `opera_db`
- 执行 `opera_database.sql` 脚本初始化数据

### 2. 项目配置
修改 [application.yml](./src/main/resources/application.yml) 中的数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/opera_db?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
    username: root
    password: 123456
```

### 3. 启动项目
- 方式一：使用Maven命令
  ```bash
  mvn spring-boot:run
  ```
- 方式二：打包后运行
  ```bash
  mvn clean package
  java -jar target/opera-system-1.0.0.jar
  ```

### 4. 访问系统
- 启动成功后访问：[http://localhost:8080](http://localhost:8080)
- 管理后台：[http://localhost:8080/admin](http://localhost:8080/admin)

### 5. 测试账号

| 角色 | 用户名 | 密码     |
|------|--------|--------|
| 管理员 | admin | 123456 |
| 普通用户 | user01 | 123456 |
| 普通用户 | user02 | 123456 |

## 主要特性

- **响应式设计**: 使用Bootstrap实现响应式布局，适配不同设备
- **前后端不分离**: 采用Thymeleaf模板引擎实现服务端渲染
- **多媒体支持**: 支持戏曲音频、图片等多媒体内容展示
- **积分激励机制**: 通过积分系统激励用户参与社区互动
- **内容丰富**: 涵盖戏曲剧种、名家、剧目、知识等多维度内容
- **管理便捷**: 提供完善的后台管理系统

## 页面路由

| 路由 | 页面 | 说明 |
|------|------|------|
| `/` | index | 首页 |
| `/login` | login | 登录 |
| `/register` | register | 注册 |
| `/operas` | operas | 经典剧目列表 |
| `/opera-detail` | opera-detail | 剧目详情 |
| `/celebrities` | celebrities | 名家风采 |
| `/celebrity-detail` | celebrity-detail | 名家详情 |
| `/knowledge` | knowledge | 戏曲知识 |
| `/article-detail` | article-detail | 文章详情 |
| `/forum` | forum | 票友论坛 |
| `/shop` | shop | 积分商城 |
| `/quiz` | quiz | 戏曲问答 |
| `/profile` | profile | 个人中心 |
| `/admin` | admin | 管理后台 |

## 静态资源路径

- **剧目海报**: `/images/operas/`（op1.jpg ~ op6.jpg）
- **剧种图片**: `/images/genres/`（jingju.jpg、yueju.jpg 等）
- **名家照片**: `/images/celebrities/`（meilanfang.jpg 等）
- **文章封面**: `/images/articles/`（1.jpg ~ 4.jpg）
- **商品图片**: `/images/products/`（product1.jpg ~ product5.jpg、p6.jpg ~ p11.jpg）
- **戏曲音频**: `/audios/`（oa1.mp3 ~ oa6.mp3）
- **戏曲视频**: `/videos/`（ov1.mp4 ~ ov6.mp4）

## 开发说明

- 项目使用UTF-8编码
- 数据库连接使用UTF-8字符集
- 文件上传大小限制为10MB
- Thymeleaf模板缓存已关闭（开发环境）

## 版权信息

© 2025 国韵戏曲平台 版权所有