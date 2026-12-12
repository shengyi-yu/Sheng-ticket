USE sheng_ticket;

CREATE TABLE IF NOT EXISTS `user_role`
(
    `id`         bigint   NOT NULL COMMENT '雪花ID',
    `userId`     bigint   NOT NULL COMMENT '用户ID',
    `roleId`     bigint   NOT NULL COMMENT '角色ID',
    `createTime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建（授予）时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_role` (`userId`, `roleId`) COMMENT '同一用户不重复绑定同一角色',
    KEY `idx_roleId` (`roleId`) COMMENT '查某角色下的所有用户',
    CONSTRAINT `fk_user_role_user` FOREIGN KEY (`userId`) REFERENCES `user` (`id`),
    CONSTRAINT `fk_user_role_role` FOREIGN KEY (`roleId`) REFERENCES `role` (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户-角色关联';

-- 给 laning 授予 USER 角色（幂等：已绑定则跳过）
INSERT IGNORE INTO `user_role` (`id`, `userId`, `roleId`)
SELECT 1001, u.`id`, 1
FROM `user` u
WHERE u.`userAccount` = 'laning';

-- 把任意账号提升为管理员（按需执行，把 admin01 换成你的账号）
-- INSERT IGNORE INTO `user_role` (`id`, `userId`, `roleId`)
-- SELECT 1002, u.`id`, 3 FROM `user` u WHERE u.`userAccount` = 'admin01';
