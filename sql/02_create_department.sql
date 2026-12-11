USE sheng_ticket;

CREATE TABLE IF NOT EXISTS `department`
(
    `id`             bigint       NOT NULL COMMENT '雪花ID',
    `departmentCode` varchar(32)  NOT NULL COMMENT '部门编码',
    `departmentName` varchar(100) NOT NULL COMMENT '部门名称',
    `parentId`       bigint                DEFAULT NULL COMMENT '上级部门ID，根部门为NULL',
    `status`         tinyint      NOT NULL DEFAULT 0 COMMENT '状态：0-启用，1-禁用',
    `isDelete`       tinyint      NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    `createTime`     datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updateTime`     datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_departmentCode` (`departmentCode`),
    KEY `idx_parentId` (`parentId`),
    CONSTRAINT `fk_department_parent`
        FOREIGN KEY (`parentId`) REFERENCES `department` (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci COMMENT = '部门';
