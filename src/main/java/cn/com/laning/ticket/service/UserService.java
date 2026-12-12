package cn.com.laning.ticket.service;

import cn.com.laning.ticket.mapper.UserMapper;
import cn.com.laning.ticket.model.dto.UserRegisterRequest;
import cn.com.laning.ticket.model.entity.User;
import cn.com.laning.ticket.model.vo.LoginUserVO;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

/**
 * 针对{user}表进行操作的service
 */
public interface UserService extends IService<User> {


    /**
     * 登录
     */
    LoginUserVO login(String userAccount, String userPassword, HttpServletRequest request);


    Long register(UserRegisterRequest request);

    LoginUserVO getLoginUser();
}
