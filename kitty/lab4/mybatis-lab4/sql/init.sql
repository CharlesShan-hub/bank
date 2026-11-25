-- =====================================================================
-- lab4：classes / student 表初始化脚本（一对多、多对一实验）
-- 在 mybatis_test 库上累积建表；重复执行会重建这两张表，恢复初始演示数据
-- 执行方式：客户端工具整体执行，或命令行
--   mysql -uroot -p -e "source sql/init.sql"
-- =====================================================================

CREATE DATABASE IF NOT EXISTS mybatis_test DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE mybatis_test;

DROP TABLE IF EXISTS student;
DROP TABLE IF EXISTS classes;

-- 班级表（一对多主表）
CREATE TABLE classes (
    id    INT AUTO_INCREMENT PRIMARY KEY COMMENT '班级ID',
    name  VARCHAR(50) NOT NULL COMMENT '班级名称',
    grade VARCHAR(20) NOT NULL COMMENT '年级'
) COMMENT '班级表';

-- 学生表（多对一从表，classes_id 关联班级）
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
