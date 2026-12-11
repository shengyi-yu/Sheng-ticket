USE sheng_ticket;

CREATE TABLE IF NOT EXISTS `user`
(
    `id`           bigint       NOT NULL COMMENT '雪花ID',
    `userAccount`  varchar(64)  NOT NULL COMMENT '登录账号',
    `userPassword` varchar(255) NOT NULL COMMENT 'BCrypt密码哈希',
    `userName`     varchar(64)  NOT NULL COMMENT '用户显示名称',
    `departmentId` bigint       NOT NULL COMMENT '所属部门ID',
    `userAvatar`   varchar(1024)         DEFAULT NULL COMMENT '用户头像URL',
    `createTime`   datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updateTime`   datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `isDelete`     tinyint      NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    `status`       tinyint      NOT NULL DEFAULT 0 COMMENT '状态：0-启用，1-禁用',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_userAccount` (`userAccount`),
    KEY `idx_departmentId` (`departmentId`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户';
