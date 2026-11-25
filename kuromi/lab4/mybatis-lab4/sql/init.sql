-- =====================================================================
-- 实验四初始化脚本：classes / student 建表与演示数据
-- 在 mybatis_test 库上累积建表；重复执行会重建这两张表并恢复初始数据
-- 执行方式：客户端工具整体执行，或命令行
--   mysql -uroot -p -e "source sql/init.sql"
-- =====================================================================

CREATE DATABASE IF NOT EXISTS mybatis_test DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE mybatis_test;

DROP TABLE IF EXISTS student;
DROP TABLE IF EXISTS classes;

-- 班级表：一对多关系中的"一"方
CREATE TABLE classes (
    id    INT AUTO_INCREMENT PRIMARY KEY COMMENT '班级编号',
    name  VARCHAR(50) NOT NULL COMMENT '班级名称',
    grade VARCHAR(20) NOT NULL COMMENT '年级'
) COMMENT '班级表';

-- 学生表：多对一关系中的"多"方，classes_id 为外键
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
