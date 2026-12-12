package cn.com.laning.ticket.controller;

import cn.com.laning.ticket.common.BaseResponse;
import cn.com.laning.ticket.common.ResultUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/ping")
    @PreAuthorize("hasRole('ADMIN')")
    public BaseResponse<String> ping() {
        return ResultUtils.success("pong，你是管理员");
    }


    

}