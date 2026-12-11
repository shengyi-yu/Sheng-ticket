package cn.com.laning.ticket.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class UserRegisterRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotBlank(message = "账号不能为空")
    @Size(min = 4, max = 20, message = "账号长度应为 4~20 位")
    private String userAccount;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度应为 6~20 位")
    private String userPassword;

    @NotBlank(message = "确认密码不能为空")
    private String checkPassword;

    @NotBlank(message = "用户名称不能为空")
    @Size(max = 20, message = "用户名称最多 20 个字符")
    private String userName;

    @NotNull(message = "所属部门不能为空")
    private Long departmentId;
}