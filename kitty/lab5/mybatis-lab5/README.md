# MyBatis 实验五工程

实验五独立工程：多对多表关联（teacher 教师表 + student 学生表 + student_teacher 中间表），纯 MyBatis + Maven，不依赖 Spring Boot。

## 环境要求

- JDK 17 及以上
- Maven 3.6+
- MySQL 5.7 / 8.x（或兼容 MySQL 协议的 MariaDB）

## 使用步骤

1. 初始化数据库（复用库中已有的 student 表；不存在时自动创建并补演示数据，只重建 teacher、student_teacher 两张表）：

   ```
   mysql -uroot -p -e "source sql/init.sql"
   ```

2. 如果本机 root 有密码，打开 `src/main/resources/mybatis-config.xml`，
   把 `password` 改成自己的密码（当前为空）。

3. 运行单元测试：

   ```
   mvn test
   ```

   也可以在 IDEA 中分别运行 `StudentDaoTest`（学生查老师）和 `TeacherDaoTest`（老师查学生、按姓名查）并截图控制台输出。

## 实验内容与代码位置

| 步骤 | 内容 | 代码入口 |
|------|------|----------|
| 1 | 创建 teacher、student_teacher 表，复用 student 表并写入测试数据 | `sql/init.sql` |
| 2 | Teacher、Student 实体类及多对多关联属性 | `entity/Teacher.java`、`entity/Student.java` |
| 3 | 查询所有学生及其对应的老师（collection） | `dao/StudentDao.java`、`mappers/StudentMapper.xml`、`StudentDaoTest` |
| 4 | 查询所有老师及其对应的学生（collection） | `dao/TeacherDao.java`、`mappers/TeacherMapper.xml`、`TeacherDaoTest` |
| 5 | 根据老师姓名查询该老师对应的所有学生 | `dao/TeacherDao.java`、`mappers/TeacherMapper.xml`、`TeacherDaoTest` |

## 工程结构

```
mybatis-lab5
├── pom.xml                          # Maven 依赖：MyBatis、MySQL 驱动、lombok、JUnit4
├── sql/init.sql                     # 建教师表、中间表 + 复用学生表 + 测试数据（可重复执行）
└── src
    ├── main
    │   ├── java/com/example/mybatis
    │   │   ├── dao                  # StudentDao / TeacherDao
    │   │   ├── entity               # Student（含 List<Teacher>）/ Teacher（含 List<Student>）
    │   │   └── utils                # MyBatisUtils：SqlSessionFactory 单例 + openSession()
    │   └── resources
    │       ├── mybatis-config.xml   # 全局配置 + 两个 mapper 注册
    │       └── mappers              # StudentMapper.xml / TeacherMapper.xml
    └── test/java/com/example/mybatis/dao   # StudentDaoTest / TeacherDaoTest
```

## 注意事项

- 初始化脚本只重建 teacher / student_teacher 两张表，student 表已存在时保留原有数据。
- 若单独在空库执行本脚本，会自动创建 student 表并补一份与实验四一致的演示数据。
- MySQL 8.x 默认认证插件为 `caching_sha2_password`，连接串已带
  `allowPublicKeyRetrieval=true`，无需额外配置即可连接。
- 测试用例只做查询，不会修改数据，可反复执行截图。
