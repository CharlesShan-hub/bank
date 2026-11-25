-- =====================================================================
-- MyBatis 实验数据库初始化脚本（覆盖 lab1 ~ lab4 全部表与数据）
-- 使用方法：在 Navicat / HeidiSQL 中直接执行本文件，或命令行
--   mysql -uroot < sql/init.sql
-- 每次执行会整库重建，恢复到初始演示数据
-- =====================================================================

DROP DATABASE IF EXISTS mybatis_test;
CREATE DATABASE mybatis_test DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE mybatis_test;

-- ---------------------------------------------------------------------
-- lab1/lab2：银行管理系统迁移表
-- ---------------------------------------------------------------------

-- 用户基本信息表（lab1 增删改查，lab3 一对一关联的主表）
CREATE TABLE user (
    id       INT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
    username VARCHAR(50)  NOT NULL UNIQUE   COMMENT '登录名',
    password VARCHAR(100) NOT NULL          COMMENT '密码',
    role     VARCHAR(20)  NOT NULL DEFAULT 'user' COMMENT '角色',
    created_at DATETIME   NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT '用户表';

-- 账户表（lab2 注解方式增删改查）
CREATE TABLE account (
    id         INT AUTO_INCREMENT PRIMARY KEY COMMENT '账户ID',
    user_id    INT      NOT NULL COMMENT '所属用户ID',
    account_no VARCHAR(20) NOT NULL COMMENT '银行卡号',
    balance    DECIMAL(12, 2) NOT NULL DEFAULT 0.00 COMMENT '余额'
) COMMENT '账户表';

INSERT INTO user (id, username, password, role) VALUES
(1, 'admin',    'admin123', 'admin'),
(2, 'zhangsan', '123456',   'user'),
(3, 'lisi',     '123456',   'user'),
(4, 'wangwu',   '123456',   'user');

INSERT INTO account (id, user_id, account_no, balance) VALUES
(1, 2, '621600000002', 1200.50),
(2, 3, '621600000003', 80.00);

-- ---------------------------------------------------------------------
-- lab3：一对一（user_card 身份信息表，user_id 关联 user 表）
-- ---------------------------------------------------------------------

CREATE TABLE user_card (
    id         INT AUTO_INCREMENT PRIMARY KEY COMMENT '身份卡ID',
    user_id    INT NOT NULL COMMENT '关联用户ID',
    real_name  VARCHAR(50)  NOT NULL COMMENT '真实姓名',
    id_card_no VARCHAR(18)  NOT NULL COMMENT '身份证号'
) COMMENT '用户身份信息表';

INSERT INTO user_card (id, user_id, real_name, id_card_no) VALUES
(1, 1, '陈志强', '110101199203154721'),
(2, 2, '林晓梅', '330106199811023650'),
(3, 3, '赵磊',   '440301199507091237');

-- ---------------------------------------------------------------------
-- lab4：一对多 / 多对一（classes 班级表 + student 学生表）
-- ---------------------------------------------------------------------

CREATE TABLE classes (
    id    INT AUTO_INCREMENT PRIMARY KEY COMMENT '班级ID',
    name  VARCHAR(50) NOT NULL COMMENT '班级名称',
    grade VARCHAR(20) NOT NULL COMMENT '年级'
) COMMENT '班级表';

CREATE TABLE student (
    id          INT AUTO_INCREMENT PRIMARY KEY COMMENT '学生ID',
    name        VARCHAR(50) NOT NULL COMMENT '姓名',
    age         INT         NULL COMMENT '年龄',
    classes_id  INT         NOT NULL COMMENT '所属班级ID'
) COMMENT '学生表';

INSERT INTO classes (id, name, grade) VALUES
(1, '软件工程2201班', '2022级'),
(2, '大数据2202班',   '2022级');

INSERT INTO student (id, name, age, classes_id) VALUES
(1, '李明轩', 20, 1),
(2, '王思彤', 19, 1),
(3, '陈嘉豪', 21, 1),
(4, '黄雨欣', 19, 2),
(5, '周子墨', 20, 2);
