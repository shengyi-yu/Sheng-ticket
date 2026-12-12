package cn.com.laning.ticket.controller;
import cn.com.laning.ticket.common.BaseResponse;
import cn.com.laning.ticket.common.ResultUtils;
import cn.com.laning.ticket.model.vo.LoginUserVO;
import cn.com.laning.ticket.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 用户接口
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @GetMapping("/me")
    public BaseResponse<LoginUserVO> me() {
        return ResultUtils.success(userService.getLoginUser());
    }


}
