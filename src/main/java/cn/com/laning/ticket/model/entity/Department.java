package cn.com.laning.ticket.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 部门。
 */
@Data
@TableName("department")
public class Department implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 雪花 ID。
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 部门编码。
     */
    private String departmentCode;

    /**
     * 部门名称。
     */
    private String departmentName;

    /**
     * 上级部门 ID，根部门为 null。
     */
    private Long parentId;

    /**
     * 部门状态：0-启用，1-禁用。
     */
    private Integer status;

    /**
     * 逻辑删除标记：0-未删除，1-已删除。
     */
    @TableLogic
    private Integer isDelete;

    /**
     * 创建时间。
     */
    private LocalDateTime createTime;

    /**
     * 更新时间。
     */
    private LocalDateTime updateTime;
}
