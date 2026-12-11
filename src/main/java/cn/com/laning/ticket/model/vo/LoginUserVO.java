package cn.com.laning.ticket.model.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
@Schema(description = "当前登录用户信息")
public class LoginUserVO implements Serializable{

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户ID")
    private Long id;

    @Schema(description = "登录账号")
    private String userAccount;

    @Schema(description = "用户显示名称")
    private String userName;

    @Schema(description = "头像URL")
    private String userAvatar;

    @Schema(description = "所属部门ID")
    private Long departmentId;

    @Schema(description = "角色编码列表")
    private List<String> roles;

}
