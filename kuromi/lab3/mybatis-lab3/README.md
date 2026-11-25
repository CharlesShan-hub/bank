# MyBatis 实验练习工程

基于 MyBatis 3.5 + Maven 构建的实验工程，未使用 Spring Boot，一次覆盖实验一 ~ 实验四所需的全部代码。
实验四另有一个独立的班级/学生关联工程，位于 `../../lab4/mybatis-lab4`。

## 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 5.7 / 8.x（兼容 MySQL 协议的 MariaDB 亦可）

## 快速开始

1. 执行初始化脚本（重复执行会删库重建，恢复初始演示数据）：

   ```
   mysql -uroot -p -e "source sql/init.sql"
   ```

2. 若本机 root 设置了密码，请修改 `src/main/resources/mybatis-config.xml`
   中 `dataSource` 的 `password` 属性（当前为空密码）。

3. 执行全部单元测试：

   ```
   mvn test
   ```

   或在 IDEA 中定位到 `src/test/java/com.demo/mybatis/dao`，单独运行某个测试类查看控制台 SQL 日志。

## 实验与代码对照表

| 实验 | 内容 | 代码入口 |
|------|------|----------|
| 实验一 | XML 方式 CRUD（user 表） | `dao/UserDao.java`、`resources/mappers/UserMapper.xml`、`UserDaoTest` |
| 实验二 | 注解方式 CRUD（account 表） | `dao/AccountDao.java`、`AccountDaoTest` |
| 实验三 | 一对一关联（user + user_card） | `UserMapper.xml` 的 `userCardMap`、`OneToOneQueryTest` |
| 实验四 | 一对多 / 多对一（classes + student） | `StudentMapper.xml`、`ClassesMapper.xml`、`OneToManyQueryTest` |

## 目录说明

```
mybatis-lab3
├── pom.xml                          # 依赖：MyBatis、mysql-connector-j、lombok、JUnit4
├── sql/init.sql                     # 建库、建表、插入演示数据
└── src
    ├── main
    │   ├── java/com.demo/mybatis
    │   │   ├── dao                  # 数据访问接口（含注解式 AccountDao）
    │   │   ├── entity               # 实体类，lombok @Data 简化样板代码
    │   │   └── utils                # MyBatisUtils：工厂单例，getSession() 获取会话
    │   └── resources
    │       ├── mybatis-config.xml   # 全局配置文件
    │       └── mappers              # XML 映射文件
    └── test/java/com.demo/mybatis/dao   # 4 个测试类，共 11 个用例
```

## 提示

- 测试会真实写入数据库（新增 testuser、删除 zhaoqiang 等），**截图前先跑一次 init.sql**。
- 连接串已包含 `allowPublicKeyRetrieval=true`，MySQL 8.x 的 caching_sha2_password 认证可直接通过。
