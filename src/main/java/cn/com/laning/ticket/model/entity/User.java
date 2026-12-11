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
 * 用户。
 */
@Data
@TableName("user")
public class User implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 雪花 ID。
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 登录账号。
     */
    private String userAccount;

    /**
     * BCrypt 密码哈希。
     */
    private String userPassword;

    /**
     * 用户显示名称。
     */
    private String userName;

    /**
     * 所属部门 ID。
     */
    private Long departmentId;

    /**
     * 头像 URL。
     */
    private String userAvatar;

    /**
     * 创建时间。
     */
    private LocalDateTime createTime;

    /**
     * 更新时间。
     */
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标记：0-未删除，1-已删除。
     */
    @TableLogic
    private Integer isDelete;

    /**
     * 用户状态：0-启用，1-禁用。
     */
    private Integer status;
}
