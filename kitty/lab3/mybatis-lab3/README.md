# MyBatis 实验工程

纯 MyBatis + Maven 练习工程，不依赖 Spring Boot，覆盖实验一 ~ 实验四的全部代码内容。
实验四另有一个只含班级/学生关联的独立工程，位于 `../../lab4/mybatis-lab4`。

## 环境要求

- JDK 17 及以上
- Maven 3.6+
- MySQL 5.7 / 8.x（或兼容 MySQL 协议的 MariaDB）

## 使用步骤

1. 初始化数据库（每次执行会整库重建，恢复初始演示数据）：

   ```
   mysql -uroot -p -e "source sql/init.sql"
   ```

2. 如果本机 root 有密码，打开 `src/main/resources/mybatis-config.xml`，
   把 `password` 改成自己的密码（当前为空）。

3. 运行全部单元测试：

   ```
   mvn test
   ```

   也可以在 IDEA 中打开 `src/test/java/com/example/mybatis/dao` 下的测试类，逐个方法运行并截图。

## 各实验对应的代码位置

| 实验 | 内容 | 代码入口 |
|------|------|----------|
| 实验一 | XML 方式 CRUD（user 表） | `dao/UserDao.java`、`resources/mappers/UserMapper.xml`、`UserDaoTest` |
| 实验二 | 注解方式 CRUD（account 表） | `dao/AccountDao.java`（@Select/@Insert/@Update/@Delete）、`AccountDaoTest` |
| 实验三 | 一对一关联（user + user_card） | `UserMapper.xml` 中的 `UserWithCardMap`、`UserCardQueryTest` |
| 实验四 | 一对多 / 多对一（classes + student） | `StudentMapper.xml`、`ClassesMapper.xml`、`ClassStudentQueryTest` |

## 工程结构

```
mybatis-lab3
├── pom.xml                          # Maven 依赖：MyBatis、MySQL 驱动、lombok、JUnit4
├── sql/init.sql                     # 建库建表 + 测试数据（可重复执行）
└── src
    ├── main
    │   ├── java/com/example/mybatis
    │   │   ├── dao                  # DAO 接口（UserDao / AccountDao / StudentDao / ClassesDao）
    │   │   ├── entity               # 实体类（User / UserCard / Account / Student / Classes）
    │   │   └── utils                # MyBatisUtils：SqlSessionFactory 单例 + openSession()
    │   └── resources
    │       ├── mybatis-config.xml   # 全局配置：日志、驼峰映射、数据源、mapper 注册
    │       └── mappers              # 4 个 XML 映射文件
    └── test/java/com/example/mybatis/dao   # 4 个测试类，共 11 个用例
```

## 注意事项

- 测试用例会插入 / 删除 / 更新数据，**截图前先执行一遍 init.sql** 恢复初始数据。
- MySQL 8.x 默认认证插件为 `caching_sha2_password`，连接串中已带
  `allowPublicKeyRetrieval=true`，无需额外配置即可连接。
