-- 用户表：username 唯一，应用层查重只做友好提示，最终以唯一索引为准
CREATE TABLE IF NOT EXISTS bank_user (
    id          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    username    VARCHAR(64)  NOT NULL COMMENT '登录名，全局唯一',
    password    VARCHAR(128) NOT NULL COMMENT '密码',
    role        VARCHAR(16)  NOT NULL DEFAULT 'user' COMMENT '角色：admin / user',
    created_at  DATETIME     NOT NULL COMMENT '创建时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_bank_user_username (username)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT '用户表';

-- 账户表：一个用户一个账户；余额用 DECIMAL 存储，禁止使用浮点类型
CREATE TABLE IF NOT EXISTS bank_account (
    id          BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
    user_id     BIGINT        NOT NULL COMMENT '所属用户',
    account_no  VARCHAR(32)   NOT NULL COMMENT '账号，转账时用于定位',
    balance     DECIMAL(19,2) NOT NULL DEFAULT 0.00 COMMENT '余额',
    status      VARCHAR(16)   NOT NULL DEFAULT '正常' COMMENT '状态：正常 / 注销',
    created_at  DATETIME      NOT NULL COMMENT '创建时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_bank_account_no (account_no),
    UNIQUE KEY uk_bank_account_user (user_id),
    CONSTRAINT fk_bank_account_user FOREIGN KEY (user_id) REFERENCES bank_user (id) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT '账户表';
