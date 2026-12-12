USE sheng_ticket;

CREATE TABLE IF NOT EXISTS `role`
(
    `id`         bigint      NOT NULL COMMENT '雪花ID',
    `roleCode`   varchar(32) NOT NULL COMMENT '角色编码：USER/HANDLER/ADMIN（程序判断权限用，定死后不可改）',
    `roleName`   varchar(64) NOT NULL COMMENT '角色名称（展示用，可修改）',
    `isDelete`   tinyint     NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    `createTime` datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updateTime` datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_roleCode` (`roleCode`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色';

-- 三个固定角色（幂等：重复执行不报错）
INSERT IGNORE INTO `role` (`id`, `roleCode`, `roleName`) VALUES
    (1, 'USER', '普通用户'),
    (2, 'HANDLER', '处理人'),
    (3, 'ADMIN', '管理员');
