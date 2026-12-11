package cn.com.laning.ticket.model.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class UserLoginRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // 账号
    private String userAccount;

    // password
    private String userPassword;

}
