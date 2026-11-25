# 银行管理系统后端

Spring Boot 3.4 + Java 17 + MySQL 8，标准三层结构，直接读写数据库，不做缓存。

## 分层

```
Controller（接口层）
    ▼
BankService（业务层，注册与转账在这里加事务）
    ▼
BankRepository（数据访问层，JdbcTemplate + SQL）
    ▼
MySQL 8
```

| 层 | 类 | 职责 |
|---|---|---|
| 接口层 | `controller/*` | 参数校验、组装响应 |
| 业务层 | `service/BankService` | 业务规则、事务边界 |
| 数据访问 | `core/BankRepository` | SQL 执行、行映射、自增主键回填 |
| 领域模型 | `model/User`、`model/Account` | 纯 POJO |
| 配置 | `config/*` | 演示数据预置、全局异常处理 |

## 数据库

| 表 | 说明 |
|---|---|
| `bank_user` | 用户，`username` 唯一 |
| `bank_account` | 账户，`account_no` 唯一、`user_id` 唯一，外键级联删除 |

余额使用 `DECIMAL(19,2)`。账号规则为 `6228 + 用户 ID 六位补零`。

- `application.yml` 中 `createDatabaseIfNotExist=true`，首次启动自动建库
- `schema.sql` 使用 `CREATE TABLE IF NOT EXISTS`，重复执行不报错
- 启动时数据库为空才写入演示数据，重启不会重置

## 接口文档

启动后可直接在线调试：

- Swagger UI：`http://localhost:6995/swagger-ui.html`
- OpenAPI JSON：`http://localhost:6995/v3/api-docs`

## 接口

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
| GET | `/api/accounts` | 账户列表（含用户名） |
| PUT | `/api/accounts/{id}` | 编辑账户余额与状态 |
| POST | `/api/accounts/{id}/close` | 注销账户（软删除） |

时间统一返回 `yyyy-MM-dd HH:mm:ss`。

## 事务与并发

- `register`：建用户 + 开户在同一事务，失败不会留下孤儿用户
- `transfer`：扣款与入账在同一事务
- 取款/转账使用条件扣款 `WHERE balance >= ?`，避免并发下的余额透支

## 与前端配合

前端在 `../frontend`，接口出口为 `src/api/bank.js`，数据来源由 `src/config.js` 控制：

```js
// false（默认）：连接本后端，数据保存在 MySQL
// true：不连后端，数据保存在浏览器 localStorage
export const PURE_FRONTEND_MODE = false
```

开发环境下 Vite 已把 `/api` 代理到 `http://localhost:6995`。

## 运行

1. 准备 MySQL 8，账号需要有建库权限（或提前手动创建 `bank` 库）
2. 修改 `application.yml` 中的 `url`、`username`、`password`
3. 启动应用，首次启动自动建库建表并写入演示数据

演示账号：`admin / 123456`（管理员），`zhangsan`、`lisi`、`wangwu`（普通用户，密码同为 `123456`）。

密码明文保存仅为课程作业简化。
