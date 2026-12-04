# MyBatis 实验五练习工程

实验五独立工程：教师（teacher）与学生（student）的多对多关联查询，通过中间表 student_teacher 拆解，基于 MyBatis 3.5 + Maven 构建，未使用 Spring Boot。

## 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 5.7 / 8.x（兼容 MySQL 协议的 MariaDB 亦可）

## 快速开始

1. 执行初始化脚本（重建 teacher / student_teacher，复用库中已有的 student 表）：

   ```
   mysql -uroot -p -e "source sql/init.sql"
   ```

2. 若本机 root 设置了密码，请修改 `src/main/resources/mybatis-config.xml`
   中 `dataSource` 的 `password` 属性（当前为空密码）。

3. 执行单元测试：

   ```
   mvn test
   ```

   或在 IDEA 中单独运行 `ManyToManyQueryTest` 的三个方法，观察控制台 SQL 日志并截图。

## 实验内容与代码位置

| 步骤 | 内容 | 代码入口 |
|------|------|----------|
| 1 | 创建 teacher、student_teacher 表，复用 student 表并写入测试数据 | `sql/init.sql` |
| 2 | Teacher、Student 实体类及多对多关联属性 | `entity/Teacher.java`、`entity/Student.java` |
| 3 | 查询所有学生及其对应的教师（collection） | `dao/StudentDao.java`、`mappers/StudentMapper.xml`、`ManyToManyQueryTest#testListStudentsWithTeachers` |
| 4 | 查询所有教师及其名下的学生（collection） | `dao/TeacherDao.java`、`mappers/TeacherMapper.xml`、`ManyToManyQueryTest#testListTeachersWithStudents` |
| 5 | 根据教师姓名查询该教师对应的所有学生 | `dao/TeacherDao.java`、`mappers/TeacherMapper.xml`、`ManyToManyQueryTest#testListTeachersWithStudentsByName` |

## 目录说明

```
mybatis-lab5
├── pom.xml                          # 依赖：MyBatis、mysql-connector-j、lombok、JUnit4
├── sql/init.sql                     # 建教师表、中间表 + 复用学生表 + 演示数据
└── src
    ├── main
    │   ├── java/com.demo/mybatis
    │   │   ├── dao                  # StudentDao / TeacherDao
    │   │   ├── entity               # Student（含 List<Teacher>）/ Teacher（含 List<Student>）
    │   │   └── utils                # MyBatisUtils：工厂单例，getSession() 获取会话
    │   └── resources
    │       ├── mybatis-config.xml   # 全局配置文件 + 两个 mapper 注册
    │       └── mappers              # StudentMapper.xml / TeacherMapper.xml
    └── test/java/com.demo/mybatis/dao   # ManyToManyQueryTest
```

## 提示

- 初始化脚本只重建 teacher / student_teacher，student 表已存在时保留原有数据。
- 若在空库单独执行本脚本，会自动创建 student 表并补一份与实验四一致的演示数据。
- 测试用例只做查询，不会修改数据，可反复执行截图。
- 连接串已包含 `allowPublicKeyRetrieval=true`，MySQL 8.x 的 caching_sha2_password 认证可直接通过。
