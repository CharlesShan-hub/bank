# 银行管理系统后端

Spring Boot 3.4 + Java 17 + MySQL 8。原先是纯内存实现（`ConcurrentHashMap`），现在改为 **内存缓存 + 数据库持久化**：读走缓存，写先落库，缓存由数据库驱动刷新。

## 整体架构

```
Controller（接口层，URL 与返回结构保持不变）
    │
    ▼
BankStore（缓存层 + 事务入口）
    │             ├─ 读：直接命中 ConcurrentHashMap
    │             └─ 写：@Transactional → 调 Repository
    ▼
BankRepository（数据访问层，纯 JdbcTemplate 与行映射）
    │
    ▼
MySQL 8
```

| 层 | 类 | 职责 |
|---|---|---|
| 接口层 | `controller/*` | 参数校验、组装响应 |
| 缓存与事务 | `core/BankStore` | 全量缓存、落库、事务级业务操作 |
| 数据访问 | `core/BankRepository` | SQL 执行、行映射、自增主键回填 |
| 领域模型 | `model/User`、`model/Account` | 纯 POJO |
| 配置 | `config/*` | 演示数据预置、全局异常处理 |

## 数据流

**读**：`Controller → BankStore 内存缓存`，启动时已全量装载，不做懒加载，不命中率问题。

**写**：
1. `BankStore` 进入 `@Transactional` 方法
2. `BankRepository` 执行 SQL
3. 事务提交后（`afterCommit`）刷新缓存

数据库始终是权威，缓存只是热副本。事务回滚时缓存不会被污染。

## 本次修改内容

### 1. 依赖与配置
- `pom.xml` 新增 `spring-boot-starter-jdbc` 与 `mysql-connector-j`
- `application.yml` 配置数据源，`createDatabaseIfNotExist=true` 自动建库
- 新增 `schema.sql`，用 `CREATE TABLE IF NOT EXISTS` 建表，启动时重复执行不报错

### 2. 新增数据访问层
`BankRepository` 用 `JdbcTemplate` 完成增删改查，插入用户/账户时回填数据库自增主键。余额操作提供两条专用 SQL：

```sql
-- 条件扣款：余额足够才扣，返回 0 表示余额不足
UPDATE bank_account SET balance = balance - ? WHERE id = ? AND balance >= ?;
```

### 3. 改造 BankStore
- 删除 `AtomicLong` 自增，主键交给数据库
- 新增 `warmUp()`：启动时从数据库全量加载缓存
- 写操作先落库，事务提交后再更新缓存
- 新增事务级方法：`register`、`deposit`、`withdraw`、`transfer`
- 删除账号时由数据库外键级联清理账户

### 4. 改造种子数据
`DataSeeder` 改为幂等：启动先预热缓存，库里已有用户就跳过演示数据，重启不再重置数据。

### 5. 并发与一致性
- 取款/转账使用条件扣款，避免“读余额 → 判断 → 写回”的丢更新问题
- 存款、取款、转账、注册都包在事务内
- 用户名、账号的唯一性由唯一索引兜底，`DuplicateKeyException` 统一转成 400

## 表结构

| 表 | 说明 |
|---|---|
| `bank_user` | 用户，`username` 唯一 |
| `bank_account` | 账户，`account_no` 唯一、`user_id` 唯一，外键级联删除 |

余额使用 `DECIMAL(19,2)`，不使用浮点类型。

## 接口

接口路径、请求体、返回结构均未变化，前端无需改动：

| 方法 | 路径 | 说明 |
|---|---|---|
| POST | `/api/register` | 注册并自动开户 |
| POST | `/api/login` | 登录 |
| GET | `/api/account/{userId}` | 查询账户与余额 |
| POST | `/api/account/{userId}/deposit` | 存款 |
| POST | `/api/account/{userId}/withdraw` | 取款 |
| POST | `/api/account/{userId}/transfer` | 转账 |
| GET | `/api/users` | 用户列表 |
| PUT | `/api/users/{id}` | 编辑用户 |
| DELETE | `/api/users/{id}` | 删除用户 |

## 运行

1. 准备 MySQL 8，账号需要有建库权限（或提前手动创建 `bank` 库）
2. 修改 `application.yml` 中的 `url`、`username`、`password` 为实际环境
3. 启动应用，首次启动会自动建库建表并写入演示数据

演示账号：`admin / 123456`（管理员），`zhangsan`、`lisi`、`wangwu`（普通用户，密码同为 `123456`）。

## 说明

- 缓存无过期与淘汰，适用于单实例部署；多实例下各节点缓存不会自动同步
- 密码仍为明文保存，仅为课程作业简化
