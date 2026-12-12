package cn.com.laning.ticket.controller;

import cn.com.laning.ticket.common.BaseResponse;
import cn.com.laning.ticket.common.ResultUtils;
import cn.com.laning.ticket.exception.ErrorCode;
import cn.com.laning.ticket.exception.ThrowUtils;
import cn.com.laning.ticket.model.dto.UserLoginRequest;
import cn.com.laning.ticket.model.dto.UserRegisterRequest;
import cn.com.laning.ticket.model.vo.LoginUserVO;
import cn.com.laning.ticket.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Resource
    private UserService userService;

    @PostMapping("/login")
    public BaseResponse<LoginUserVO> login(@RequestBody UserLoginRequest userLoginRequest, HttpServletRequest request){
        ThrowUtils.throwIf(userLoginRequest==null, ErrorCode.PARAMS_ERROR);
        String userAccount = userLoginRequest.getUserAccount();
        String userPassword = userLoginRequest.getUserPassword();
        LoginUserVO userVO = userService.login(userAccount, userPassword, request);
        return ResultUtils.success(userVO);
    }

    @PostMapping("/register")
    public BaseResponse<Long> register(@RequestBody @Valid UserRegisterRequest userRegisterRequest){
        return ResultUtils.success(userService.register(userRegisterRequest));
    }

    @PostMapping("/logout")
    public BaseResponse<Boolean> logout(HttpServletRequest request) {
        SecurityContextHolder.clearContext();          // 清掉当前线程的登录态
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();                      // 删掉 Redis 里的 Session
        }
        return ResultUtils.success(true);
    }
}
