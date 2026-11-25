-- =====================================================================
-- MyBatis 实验初始化脚本（一次覆盖 lab1 ~ lab4 的建库建表与测试数据）
-- 执行方式：客户端工具中整体执行，或命令行 mysql -uroot < sql/init.sql
-- 脚本每次运行都会删除并重建 mybatis_test 库，用于恢复初始演示数据
-- =====================================================================

DROP DATABASE IF EXISTS mybatis_test;
CREATE DATABASE mybatis_test DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE mybatis_test;

-- =====================================================================
-- 第一部分：lab1 / lab2 银行管理系统迁移表（user、account）
-- =====================================================================

-- 用户基本信息表：lab1 的 CRUD 主表，lab3 一对一关联中的主表
CREATE TABLE user (
    id         INT AUTO_INCREMENT PRIMARY KEY COMMENT '用户编号',
    username   VARCHAR(50)  NOT NULL UNIQUE COMMENT '登录账号',
    password   VARCHAR(100) NOT NULL COMMENT '登录密码',
    role       VARCHAR(20)  NOT NULL DEFAULT 'user' COMMENT '用户角色',
    created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间'
) COMMENT '用户信息表';

-- 账户表：lab2 注解方式操作
CREATE TABLE account (
    id         INT AUTO_INCREMENT PRIMARY KEY COMMENT '账户编号',
    user_id    INT      NOT NULL COMMENT '归属用户',
    account_no VARCHAR(20) NOT NULL COMMENT '卡号',
    balance    DECIMAL(12, 2) NOT NULL DEFAULT 0.00 COMMENT '账户余额'
) COMMENT '银行账户表';

INSERT INTO user (id, username, password, role) VALUES
(1, 'admin',    'admin@2024', 'admin'),
(2, 'liuyang',  '123456',     'user'),
(3, 'sunjie',   '123456',     'user'),
(4, 'zhaoqiang','123456',     'user');

INSERT INTO account (id, user_id, account_no, balance) VALUES
(1, 2, '62220223020101', 3000.00),
(2, 3, '62220223020102', 15.75),
(3, 4, '62220223020104', 66.66);

-- =====================================================================
-- 第二部分：lab3 一对一（user_card 身份卡，经 user_id 挂到 user）
-- =====================================================================

CREATE TABLE user_card (
    id         INT AUTO_INCREMENT PRIMARY KEY COMMENT '身份卡编号',
    user_id    INT NOT NULL COMMENT '所属用户',
    real_name  VARCHAR(50)  NOT NULL COMMENT '真实姓名',
    id_card_no VARCHAR(18)  NOT NULL COMMENT '身份证号码'
) COMMENT '用户身份卡表';

INSERT INTO user_card (id, user_id, real_name, id_card_no) VALUES
(1, 1, '刘洋', '120103199605187512'),
(2, 2, '孙洁', '510104199910225826'),
(3, 3, '赵强', '370202199403163114');

-- =====================================================================
-- 第三部分：lab4 一对多 / 多对一（classes、student）
-- =====================================================================

CREATE TABLE classes (
    id    INT AUTO_INCREMENT PRIMARY KEY COMMENT '班级编号',
    name  VARCHAR(50) NOT NULL COMMENT '班级名称',
    grade VARCHAR(20) NOT NULL COMMENT '年级'
) COMMENT '班级表';

CREATE TABLE student (
    id         INT AUTO_INCREMENT PRIMARY KEY COMMENT '学生编号',
    name       VARCHAR(50) NOT NULL COMMENT '学生姓名',
    age        INT         NULL COMMENT '年龄',
    classes_id INT         NOT NULL COMMENT '班级外键'
) COMMENT '学生表';

INSERT INTO classes (id, name, grade) VALUES
(1, '计科2301班', '2023级'),
(2, '软工2302班', '2023级');

INSERT INTO student (id, name, age, classes_id) VALUES
(1, '吴宇轩', 19, 1),
(2, '郑安妮', 20, 1),
(3, '冯浩然', 21, 1),
(4, '许静怡', 19, 2),
(5, '杨子豪', 20, 2);
