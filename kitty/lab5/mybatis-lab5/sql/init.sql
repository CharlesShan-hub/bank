-- =====================================================================
-- lab5：teacher / student_teacher 表初始化脚本（多对多实验）
-- 在 mybatis_test 库上累积建表；student 表复用实验四的结构与数据，
-- 已存在时不会重建、也不会清空原有学生数据
-- 执行方式：客户端工具整体执行，或命令行
--   mysql -uroot -p -e "source sql/init.sql"
-- =====================================================================

CREATE DATABASE IF NOT EXISTS mybatis_test DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE mybatis_test;

DROP TABLE IF EXISTS student_teacher;
DROP TABLE IF EXISTS teacher;

-- 学生表（复用实验四，若库中不存在则按同样的结构创建）
CREATE TABLE IF NOT EXISTS student (
    id          INT AUTO_INCREMENT PRIMARY KEY COMMENT '学生ID',
    name        VARCHAR(50) NOT NULL COMMENT '姓名',
    age         INT         NULL COMMENT '年龄',
    classes_id  INT         NOT NULL COMMENT '所属班级ID'
) COMMENT '学生表';

-- 教师表（多对多另一端）
CREATE TABLE teacher (
    id      INT AUTO_INCREMENT PRIMARY KEY COMMENT '教师ID',
    name    VARCHAR(50) NOT NULL COMMENT '姓名',
    title   VARCHAR(30) NULL COMMENT '职称',
    subject VARCHAR(50) NULL COMMENT '教授科目'
) COMMENT '教师表';

-- 学生-教师中间关联表（多对多）
CREATE TABLE student_teacher (
    student_id INT NOT NULL COMMENT '学生ID',
    teacher_id INT NOT NULL COMMENT '教师ID',
    PRIMARY KEY (student_id, teacher_id)
) COMMENT '学生教师关联表';

-- 单独执行本脚本时学生表可能为空，补一份与实验四一致的演示数据
INSERT INTO student (id, name, age, classes_id)
SELECT t.id, t.name, t.age, t.classes_id
FROM (
    SELECT 1 AS id, '李明轩' AS name, 20 AS age, 1 AS classes_id
    UNION ALL SELECT 2, '王思彤', 19, 1
    UNION ALL SELECT 3, '陈嘉豪', 21, 1
    UNION ALL SELECT 4, '黄雨欣', 19, 2
    UNION ALL SELECT 5, '周子墨', 20, 2
) t
WHERE NOT EXISTS (SELECT 1 FROM student);

INSERT INTO teacher (id, name, title, subject) VALUES
(1, '张伟',  '教授',   'Java 框架开发'),
(2, '李娜',  '副教授', '数据库原理'),
(3, '王强',  '讲师',   'Web 前端技术');

-- 多对多关联：一名学生可选多位老师，一位老师可带多名学生
INSERT INTO student_teacher (student_id, teacher_id) VALUES
(1, 1),
(1, 2),
(2, 1),
(2, 3),
(3, 2),
(4, 3),
(5, 1),
(5, 2),
(5, 3);
