# MyBatis 实验四工程

实验四独立工程：一对多 / 多对一表关联（classes 班级表 + student 学生表），纯 MyBatis + Maven，不依赖 Spring Boot。

## 环境要求

- JDK 17 及以上
- Maven 3.6+
- MySQL 5.7 / 8.x（或兼容 MySQL 协议的 MariaDB）

## 使用步骤

1. 初始化数据库（只重建 classes / student 两张表，不影响库里其他表）：

   ```
   mysql -uroot -p -e "source sql/init.sql"
   ```

2. 如果本机 root 有密码，打开 `src/main/resources/mybatis-config.xml`，
   把 `password` 改成自己的密码（当前为空）。

3. 运行单元测试：

   ```
   mvn test
   ```

   也可以在 IDEA 中分别运行 `StudentDaoTest`（多对一）和 `ClassesDaoTest`（一对多）并截图控制台输出。

## 实验内容与代码位置

| 步骤 | 内容 | 代码入口 |
|------|------|----------|
| 1 | 创建 classes、student 表与测试数据 | `sql/init.sql` |
| 2 | Classes、Student 实体类 | `entity/Classes.java`、`entity/Student.java` |
| 3 | 查询所有学生及其所属班级（多对一 association） | `dao/StudentDao.java`、`mappers/StudentMapper.xml`、`StudentDaoTest` |
| 4 | 查询所有班级及班内学生（一对多 collection） | `dao/ClassesDao.java`、`mappers/ClassesMapper.xml`、`ClassesDaoTest` |

## 工程结构

```
mybatis-lab4
├── pom.xml                          # Maven 依赖：MyBatis、MySQL 驱动、lombok、JUnit4
├── sql/init.sql                     # 建班级表、学生表 + 测试数据（可重复执行）
└── src
    ├── main
    │   ├── java/com/example/mybatis
    │   │   ├── dao                  # StudentDao / ClassesDao
    │   │   ├── entity               # Student（含 Classes 属性）/ Classes（含 List<Student>）
    │   │   └── utils                # MyBatisUtils：SqlSessionFactory 单例 + openSession()
    │   └── resources
    │       ├── mybatis-config.xml   # 全局配置 + 两个 mapper 注册
    │       └── mappers              # StudentMapper.xml / ClassesMapper.xml
    └── test/java/com/example/mybatis/dao   # StudentDaoTest / ClassesDaoTest
```

## 注意事项

- 初始化脚本只建 classes / student 两张表，若库中还没有 mybatis_test 会自动创建。
- MySQL 8.x 默认认证插件为 `caching_sha2_password`，连接串已带
  `allowPublicKeyRetrieval=true`，无需额外配置即可连接。
