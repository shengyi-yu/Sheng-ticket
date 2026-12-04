package cn.com.laning.ticket.controller;

import cn.com.laning.ticket.common.BaseResponse;
import cn.com.laning.ticket.common.ResultUtils;
import cn.com.laning.ticket.model.vo.HealthVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping
    public BaseResponse<HealthVO> health() {
        return ResultUtils.success(new HealthVO("UP"));
    }
}
