-- ================================================
-- 校园社团管理系统 建库建表脚本（四人小组项目）
-- 库名：club_system
-- 四张核心表：user 用户表 / club 社团表 / activity 活动表 / sign 报名中间表
-- ================================================

DROP DATABASE IF EXISTS club_system;
CREATE DATABASE club_system DEFAULT CHARACTER SET utf8mb4;
USE club_system;

-- 1. 社团表（一对多 -> activity、user，先建：被 user 外键引用）
CREATE TABLE club (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT '编号',
    name        VARCHAR(50)  NOT NULL COMMENT '社团名称',
    intro       VARCHAR(200) COMMENT '社团简介',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT '社团表';

-- 2. 用户表：存放管理员和社团成员（多对一 -> club）
CREATE TABLE user (
    id         INT PRIMARY KEY AUTO_INCREMENT COMMENT '编号',
    username   VARCHAR(50)  NOT NULL UNIQUE COMMENT '登录账号',
    password   VARCHAR(50)  NOT NULL COMMENT '密码',
    real_name  VARCHAR(50)  COMMENT '真实姓名',
    role       VARCHAR(10)  NOT NULL DEFAULT 'student' COMMENT '角色：admin管理员/student学生',
    club_id    INT          COMMENT '所属社团（外键 club.id，管理员为空）',
    FOREIGN KEY (club_id) REFERENCES club (id)
) COMMENT '用户表';

-- 3. 活动表（一对多：一个社团发起多个活动）
CREATE TABLE activity (
    id            INT PRIMARY KEY AUTO_INCREMENT COMMENT '编号',
    club_id       INT     NOT NULL COMMENT '发起社团（外键 club.id）',
    title         VARCHAR(100) NOT NULL COMMENT '活动标题',
    content       VARCHAR(500) COMMENT '活动内容',
    activity_time DATETIME COMMENT '活动时间',
    location      VARCHAR(100) COMMENT '活动地点',
    status        INT DEFAULT 1 COMMENT '状态：1上架 0下架',
    create_time   DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    FOREIGN KEY (club_id) REFERENCES club (id)
) COMMENT '活动表';

-- 4. 报名中间表（多对多：user <-> activity 的桥梁）
CREATE TABLE sign (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT '编号',
    user_id     INT NOT NULL COMMENT '报名用户（外键 user.id）',
    activity_id INT NOT NULL COMMENT '报名活动（外键 activity.id）',
    sign_time   DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '报名时间',
    FOREIGN KEY (user_id) REFERENCES user (id),
    FOREIGN KEY (activity_id) REFERENCES activity (id)
) COMMENT '活动报名中间表';

-- ================================================
-- 种子数据
-- ================================================
-- 先建社团（user 表有外键引用 club）
INSERT INTO club (name, intro) VALUES
('篮球社', '每周三下午灯光球场训练，欢迎热爱运动的同学'),
('编程社', '一起刷算法、做项目，社内答疑氛围好'),
('摄影社', '校园采风、后期修图，器材互助');

-- 用户：1 个管理员 + 4 个学生
INSERT INTO user (username, password, real_name, role, club_id) VALUES
('admin',    '123456', '系统管理员', 'admin',   NULL),
('zhangsan', '123456', '张三',       'student', 1),
('lisi',     '123456', '李四',       'student', 1),
('wangwu',   '123456', '王五',       'student', 2),
('zhaoliu',  '123456', '赵六',       'student', NULL);

-- 活动：三个社团各发起的活动（含一个下架状态示例）
INSERT INTO activity (club_id, title, content, activity_time, location, status) VALUES
(1, '迎新篮球友谊赛',   '大一新生对抗赛，赛后聚餐',           '2026-12-20 15:00:00', '灯光球场',   1),
(1, '三分球挑战赛',     '单人三分计时挑战，冠军送球衣',       '2026-12-28 14:00:00', '室内球馆',   1),
(2, '算法冲刺训练营',   '蓝桥杯赛前冲刺，每日两题打卡',       '2026-12-22 19:00:00', '实验楼304',  1),
(2, '期末项目互助会',   'Java Web 期末项目现场答疑',          '2026-12-25 18:30:00', '实验楼201',  0),
(3, '毕业季校园采风',   '拍下毕业季最美的校园角落',           '2026-12-30 09:00:00', '图书馆前广场', 1);

-- 报名记录：多对多示例（一个人报多个活动、一个活动多人报名）
INSERT INTO sign (user_id, activity_id) VALUES
(2, 1), (2, 3),
(3, 1),
(4, 3), (4, 5);
