# MyBatis 实验四练习工程

实验四独立工程：班级（classes）与学生（student）的一对多 / 多对一关联查询，基于 MyBatis 3.5 + Maven 构建，未使用 Spring Boot。

## 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 5.7 / 8.x（兼容 MySQL 协议的 MariaDB 亦可）

## 快速开始

1. 执行初始化脚本（只重建 classes / student 两张表，重复执行恢复初始演示数据）：

   ```
   mysql -uroot -p -e "source sql/init.sql"
   ```

2. 若本机 root 设置了密码，请修改 `src/main/resources/mybatis-config.xml`
   中 `dataSource` 的 `password` 属性（当前为空密码）。

3. 执行单元测试：

   ```
   mvn test
   ```

   或在 IDEA 中单独运行 `ManyToOneQueryTest`（多对一）与 `OneToManyQueryTest`（一对多），观察控制台 SQL 日志。

## 实验内容与代码位置

| 步骤 | 内容 | 代码入口 |
|------|------|----------|
| 1 | 创建 classes、student 表与测试数据 | `sql/init.sql` |
| 2 | Classes、Student 实体类 | `entity/Classes.java`、`entity/Student.java` |
| 3 | 查询所有学生及其所属班级（多对一 association） | `dao/StudentDao.java`、`mappers/StudentMapper.xml`、`ManyToOneQueryTest` |
| 4 | 查询所有班级及班内学生（一对多 collection） | `dao/ClassesDao.java`、`mappers/ClassesMapper.xml`、`OneToManyQueryTest` |

## 目录说明

```
mybatis-lab4
├── pom.xml                          # 依赖：MyBatis、mysql-connector-j、lombok、JUnit4
├── sql/init.sql                     # 建班级表、学生表 + 演示数据
└── src
    ├── main
    │   ├── java/com.demo/mybatis
    │   │   ├── dao                  # StudentDao / ClassesDao
    │   │   ├── entity               # Student（含 Classes 属性）/ Classes（含 List<Student>）
    │   │   └── utils                # MyBatisUtils：工厂单例，getSession() 获取会话
    │   └── resources
    │       ├── mybatis-config.xml   # 全局配置文件 + 两个 mapper 注册
    │       └── mappers              # StudentMapper.xml / ClassesMapper.xml
    └── test/java/com.demo/mybatis/dao   # ManyToOneQueryTest / OneToManyQueryTest
```

## 提示

- 初始化脚本只创建 classes / student，若 mybatis_test 库不存在会自动建库。
- 连接串已包含 `allowPublicKeyRetrieval=true`，MySQL 8.x 的 caching_sha2_password 认证可直接通过。
