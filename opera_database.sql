-- ============================================
-- 国韵戏曲宣传管理系统 - 数据库初始化脚本
-- 数据库名称: opera_db
-- 版本: 1.0.0
-- 创建日期: 2025-12-17
-- ============================================

-- 创建数据库
DROP DATABASE IF EXISTS opera_db;
CREATE DATABASE opera_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE opera_db;

-- ============================================
-- 1. 用户账户管理表 (user)
-- ============================================
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(100) NOT NULL COMMENT '密码(明文)',
  `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
  `email` VARCHAR(100) DEFAULT NULL COMMENT '注册邮箱',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '绑定手机',
  `avatar_url` VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
  `role_type` VARCHAR(20) NOT NULL DEFAULT 'USER' COMMENT '角色类型: ADMIN-管理员, USER-注册用户',
  `points` INT NOT NULL DEFAULT 0 COMMENT '积分余额',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1-正常, 0-禁用',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_email` (`email`),
  KEY `idx_role_type` (`role_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户账户管理表';

-- ============================================
-- 2. 戏曲剧种管理表 (genre)
-- ============================================
DROP TABLE IF EXISTS `genre`;
CREATE TABLE `genre` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '剧种ID',
  `genre_code` VARCHAR(50) NOT NULL COMMENT '剧种编号',
  `genre_name` VARCHAR(100) NOT NULL COMMENT '剧种名称',
  `origin_place` VARCHAR(100) DEFAULT NULL COMMENT '起源地',
  `art_features` TEXT DEFAULT NULL COMMENT '艺术特点',
  `representative_operas` TEXT DEFAULT NULL COMMENT '代表剧目简介',
  `image_url` VARCHAR(255) DEFAULT NULL COMMENT '剧种图片URL',
  `opera_count` INT NOT NULL DEFAULT 0 COMMENT '代表剧目数',
  `sort_order` INT NOT NULL DEFAULT 0 COMMENT '排序序号',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1-启用, 0-禁用',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_genre_code` (`genre_code`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='戏曲剧种管理表';

-- ============================================
-- 3. 戏曲名家档案表 (celebrity)
-- ============================================
DROP TABLE IF EXISTS `celebrity`;
CREATE TABLE `celebrity` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '名家ID',
  `celebrity_code` VARCHAR(50) NOT NULL COMMENT '名家编号',
  `celebrity_name` VARCHAR(100) NOT NULL COMMENT '名家姓名',
  `genre_id` BIGINT NOT NULL COMMENT '所属剧种ID',
  `active_years` VARCHAR(50) DEFAULT NULL COMMENT '活跃年代',
  `biography` TEXT DEFAULT NULL COMMENT '生平简介',
  `representative_works` TEXT DEFAULT NULL COMMENT '代表剧目',
  `photo_url` VARCHAR(255) DEFAULT NULL COMMENT '照片URL',
  `achievements` TEXT DEFAULT NULL COMMENT '艺术成就',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1-启用, 0-禁用',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_celebrity_code` (`celebrity_code`),
  KEY `idx_genre_id` (`genre_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='戏曲名家档案表';

-- ============================================
-- 4. 经典剧目管理表 (opera)
-- ============================================
DROP TABLE IF EXISTS `opera`;
CREATE TABLE `opera` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '剧目ID',
  `opera_code` VARCHAR(50) NOT NULL COMMENT '剧目编号',
  `opera_name` VARCHAR(200) NOT NULL COMMENT '剧目名称',
  `genre_id` BIGINT NOT NULL COMMENT '所属剧种ID',
  `main_actor` VARCHAR(200) DEFAULT NULL COMMENT '主演',
  `plot_summary` TEXT DEFAULT NULL COMMENT '剧情简介',
  `art_features` TEXT DEFAULT NULL COMMENT '艺术特色',
  `poster_url` VARCHAR(255) DEFAULT NULL COMMENT '海报URL',
  `video_url` VARCHAR(255) DEFAULT NULL COMMENT '视频链接',
  `audio_url` VARCHAR(255) DEFAULT NULL COMMENT '音频链接',
  `performance_year` VARCHAR(20) DEFAULT NULL COMMENT '演出年份',
  `view_count` INT NOT NULL DEFAULT 0 COMMENT '浏览次数',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1-启用, 0-禁用',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_opera_code` (`opera_code`),
  KEY `idx_genre_id` (`genre_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='经典剧目管理表';

-- ============================================
-- 5. 戏曲知识文章表 (knowledge_article)
-- ============================================
DROP TABLE IF EXISTS `knowledge_article`;
CREATE TABLE `knowledge_article` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '文章ID',
  `title` VARCHAR(200) NOT NULL COMMENT '文章标题',
  `category` VARCHAR(50) NOT NULL COMMENT '分类: 行当角色/脸谱艺术/服饰道具/唱腔曲调等',
  `content` LONGTEXT NOT NULL COMMENT '富文本内容',
  `cover_image` VARCHAR(255) DEFAULT NULL COMMENT '封面图片URL',
  `author_id` BIGINT DEFAULT NULL COMMENT '作者ID',
  `view_count` INT NOT NULL DEFAULT 0 COMMENT '阅读次数',
  `publish_date` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布日期',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1-已发布, 0-草稿',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_category` (`category`),
  KEY `idx_author_id` (`author_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='戏曲知识文章表';

-- ============================================
-- 6. 票友论坛帖子表 (post)
-- ============================================
DROP TABLE IF EXISTS `post`;
CREATE TABLE `post` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '帖子ID',
  `user_id` BIGINT NOT NULL COMMENT '作者ID',
  `topic_tag` VARCHAR(50) DEFAULT NULL COMMENT '话题标签: 京剧赏析/越剧流派/脸谱艺术等',
  `title` VARCHAR(200) NOT NULL COMMENT '帖子标题',
  `content` TEXT NOT NULL COMMENT '帖子内容',
  `images` TEXT DEFAULT NULL COMMENT '图片URL列表(JSON格式)',
  `view_count` INT NOT NULL DEFAULT 0 COMMENT '浏览次数',
  `comment_count` INT NOT NULL DEFAULT 0 COMMENT '评论数量',
  `like_count` INT NOT NULL DEFAULT 0 COMMENT '点赞数量',
  `audit_status` TINYINT NOT NULL DEFAULT 0 COMMENT '审核状态: 0-待审核, 1-已通过, 2-未通过',
  `audit_time` DATETIME DEFAULT NULL COMMENT '审核时间',
  `auditor_id` BIGINT DEFAULT NULL COMMENT '审核人ID',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1-正常, 0-已删除',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发帖时间',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_topic_tag` (`topic_tag`),
  KEY `idx_audit_status` (`audit_status`),
  KEY `idx_created_time` (`created_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='票友论坛帖子表';

-- ============================================
-- 7. 多场景评论表 (comment)
-- ============================================
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '评论ID',
  `target_type` VARCHAR(20) NOT NULL COMMENT '目标类型: POST-帖子, OPERA-剧目, ARTICLE-文章',
  `target_id` BIGINT NOT NULL COMMENT '目标ID',
  `user_id` BIGINT NOT NULL COMMENT '评论者ID',
  `parent_id` BIGINT DEFAULT NULL COMMENT '父评论ID(用于回复)',
  `content` TEXT NOT NULL COMMENT '评论内容',
  `audit_status` TINYINT NOT NULL DEFAULT 0 COMMENT '审核状态: 0-待审核, 1-已通过, 2-未通过',
  `audit_time` DATETIME DEFAULT NULL COMMENT '审核时间',
  `auditor_id` BIGINT DEFAULT NULL COMMENT '审核人ID',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1-正常, 0-已删除',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '评论时间',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_target` (`target_type`, `target_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_parent_id` (`parent_id`),
  KEY `idx_audit_status` (`audit_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='多场景评论表';

-- ============================================
-- 8. 积分商城商品表 (product)
-- ============================================
DROP TABLE IF EXISTS `product`;
CREATE TABLE `product` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '商品ID',
  `product_name` VARCHAR(200) NOT NULL COMMENT '商品名称',
  `product_type` VARCHAR(50) NOT NULL COMMENT '商品类型: 数字权益/实体周边/演出票务',
  `required_points` INT NOT NULL COMMENT '所需积分',
  `stock_quantity` INT NOT NULL DEFAULT 0 COMMENT '库存数量',
  `description` TEXT DEFAULT NULL COMMENT '商品描述',
  `cover_image` VARCHAR(255) DEFAULT NULL COMMENT '封面图URL',
  `is_limited` TINYINT NOT NULL DEFAULT 0 COMMENT '是否限量: 1-是, 0-否',
  `sort_order` INT NOT NULL DEFAULT 0 COMMENT '排序序号',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1-上架, 0-下架',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_product_type` (`product_type`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='积分商城商品表';

-- ============================================
-- 9. 积分兑换记录表 (redemption_record)
-- ============================================
DROP TABLE IF EXISTS `redemption_record`;
CREATE TABLE `redemption_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `product_id` BIGINT NOT NULL COMMENT '商品ID',
  `product_name` VARCHAR(200) NOT NULL COMMENT '商品名称',
  `points_used` INT NOT NULL COMMENT '使用积分',
  `redemption_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '兑换时间',
  `status` VARCHAR(20) NOT NULL DEFAULT 'PENDING' COMMENT '状态: PENDING-待处理, COMPLETED-已完成, CANCELLED-已取消',
  `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_product_id` (`product_id`),
  KEY `idx_redemption_time` (`redemption_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='积分兑换记录表';

-- ============================================
-- 10. 用户收藏表 (user_favorite)
-- ============================================
DROP TABLE IF EXISTS `user_favorite`;
CREATE TABLE `user_favorite` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '收藏ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `target_type` VARCHAR(20) NOT NULL COMMENT '目标类型: OPERA-剧目, CELEBRITY-名家, ARTICLE-文章',
  `target_id` BIGINT NOT NULL COMMENT '目标ID',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_target` (`user_id`, `target_type`, `target_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_target` (`target_type`, `target_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户收藏表';

-- ============================================
-- 11. 系统公告表 (announcement)
-- ============================================
DROP TABLE IF EXISTS `announcement`;
CREATE TABLE `announcement` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `title` VARCHAR(200) NOT NULL COMMENT '公告标题',
  `content` TEXT NOT NULL COMMENT '公告内容',
  `publisher_id` BIGINT NOT NULL COMMENT '发布人ID',
  `publish_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1-启用, 0-禁用',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_publish_time` (`publish_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统公告表';

-- ============================================
-- 12. 积分流水表 (points_log)
-- ============================================
DROP TABLE IF EXISTS `points_log`;
CREATE TABLE `points_log` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '流水ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `change_type` VARCHAR(20) NOT NULL COMMENT '变动类型: EARN-获得, CONSUME-消费',
  `change_reason` VARCHAR(100) NOT NULL COMMENT '变动原因: 发帖/评论/兑换商品等',
  `points_change` INT NOT NULL COMMENT '积分变动(正数为增加,负数为减少)',
  `points_before` INT NOT NULL COMMENT '变动前积分',
  `points_after` INT NOT NULL COMMENT '变动后积分',
  `related_id` BIGINT DEFAULT NULL COMMENT '关联ID(帖子ID/商品ID等)',
  `created_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_created_time` (`created_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='积分流水表';

-- ============================================
-- 初始化数据
-- ============================================

-- 插入管理员账户
INSERT INTO `user` (`username`, `password`, `nickname`, `email`, `role_type`, `points`, `status`) VALUES
('admin', '123456', '系统管理员', 'admin@opera.com', 'ADMIN', 10000, 1),
('user01', '123456', '戏曲爱好者01', 'user01@opera.com', 'USER', 500, 1),
('user02', '123456', '戏曲爱好者02', 'user02@opera.com', 'USER', 300, 1);

-- 插入戏曲剧种
INSERT INTO `genre` (`genre_code`, `genre_name`, `origin_place`, `art_features`, `representative_operas`, `opera_count`, `sort_order`) VALUES
('JJ', '京剧', '北京', '唱腔以西皮、二黄为主，用胡琴、锣鼓等伴奏，场景布置注重写意', '《贵妃醉酒》《霸王别姬》《空城计》', 15, 1),
('YJ', '越剧', '浙江嵊州', '以抒情见长，声音优美动听，表演真切动人，唯美典雅', '《梁山伯与祝英台》《红楼梦》《西厢记》', 12, 2),
('HMX', '黄梅戏', '安徽安庆', '唱腔淳朴流畅，表演质朴细腻，以抒发真挚情感见长', '《天仙配》《女驸马》《牛郎织女》', 10, 3),
('YJ2', '豫剧', '河南', '唱腔铿锵有力，行腔酣畅，吐字清晰，韵味醇美', '《花木兰》《穆桂英挂帅》《七品芝麻官》', 8, 4),
('CJ', '川剧', '四川', '独特的变脸、喷火、水袖等绝技，唱腔高亢激越', '《白蛇传》《金山寺》《秋江》', 7, 5);

-- 插入戏曲名家
INSERT INTO `celebrity` (`celebrity_code`, `celebrity_name`, `genre_id`, `active_years`, `biography`, `representative_works`) VALUES
('MLP', '梅兰芳', 1, '1894-1961', '京剧表演艺术大师，旦角泰斗，梅派创始人', '《贵妃醉酒》《霸王别姬》《宇宙锋》'),
('YFY', '袁雪芬', 2, '1922-2011', '越剧表演艺术家，袁派创始人', '《梁山伯与祝英台》《祥林嫂》'),
('YHY', '严凤英', 3, '1930-1968', '黄梅戏表演艺术家，黄梅戏发展的重要推动者', '《天仙配》《女驸马》'),
('CPH', '常香玉', 4, '1923-2004', '豫剧表演艺术家，常派创始人', '《花木兰》《拷红》'),
('CQY', '陈巧茹', 5, '1917-1994', '川剧表演艺术家，擅长变脸绝技', '《秋江》《打神告庙》');

-- 插入经典剧目
INSERT INTO `opera` (`opera_code`, `opera_name`, `genre_id`, `main_actor`, `plot_summary`, `art_features`, `performance_year`) VALUES
('OP001', '贵妃醉酒', 1, '梅兰芳', '描写唐明皇宠妃杨玉环在百花亭醉酒的故事', '梅派代表作，唱腔华丽，身段优美', '1922'),
('OP002', '梁山伯与祝英台', 2, '袁雪芬、范瑞娟', '中国四大民间爱情故事之一，梁祝化蝶的千古绝唱', '唱腔优美，表演细腻，极具艺术感染力', '1945'),
('OP003', '天仙配', 3, '严凤英、王少舫', '七仙女与董永的爱情故事', '旋律优美，表演质朴，充满浪漫主义色彩', '1953'),
('OP004', '花木兰', 4, '常香玉', '花木兰替父从军的英雄故事', '唱腔激昂，表演英武，展现巾帼英雄气概', '1951'),
('OP005', '白蛇传', 5, '陈巧茹', '白娘子与许仙的爱情传奇', '川剧变脸绝技的经典呈现', '1960');

-- 插入戏曲知识文章
INSERT INTO `knowledge_article` (`title`, `category`, `content`, `author_id`) VALUES
('京剧四大行当详解', '行当角色', '<h2>京剧四大行当</h2><p>京剧行当分为生、旦、净、丑四大类...</p>', 1),
('京剧脸谱的色彩寓意', '脸谱艺术', '<h2>脸谱色彩</h2><p>红色代表忠勇，黑色代表刚正...</p>', 1),
('戏曲服饰中的蟒袍', '服饰道具', '<h2>蟒袍</h2><p>蟒袍是戏曲舞台上帝王将相的专用服饰...</p>', 1);

-- 插入积分商城商品
INSERT INTO `product` (`product_name`, `product_type`, `required_points`, `stock_quantity`, `description`, `is_limited`) VALUES
('京剧名段高清视频(30天会员)', '数字权益', 500, 999, '畅享京剧名家名段高清视频30天', 0),
('戏曲脸谱书签套装', '实体周边', 200, 50, '精美京剧脸谱书签6枚装', 1),
('梅兰芳大剧院演出票', '演出票务', 2000, 10, '梅兰芳大剧院VIP座位票一张', 1),
('越剧经典唱段音频专辑', '数字权益', 300, 999, '越剧十大经典唱段音频合集', 0),
('戏曲文化衫', '实体周边', 800, 30, '纯棉戏曲主题文化衫', 1);

-- 插入系统公告
INSERT INTO `announcement` (`title`, `content`, `publisher_id`) VALUES
('欢迎来到国韵戏曲平台', '国韵戏曲平台致力于传播和弘扬中华传统戏曲文化，欢迎广大戏曲爱好者加入！', 1),
('积分规则说明', '发帖获得10积分，评论获得5积分，每日签到获得2积分。', 1);

-- ============================================
-- 数据库初始化完成
-- ============================================
