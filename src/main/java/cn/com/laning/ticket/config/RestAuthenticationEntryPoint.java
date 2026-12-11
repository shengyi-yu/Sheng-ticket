package cn.com.laning.ticket.config;

import cn.com.laning.ticket.common.ResultUtils;
import cn.com.laning.ticket.exception.ErrorCode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import java.io.IOException;

/**
 * 未登录时返回统一 JSON。
 */
@Component
public class RestAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper;

    public RestAuthenticationEntryPoint(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);          // HTTP 401
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);        // 告诉浏览器这是 JSON
        response.setCharacterEncoding("UTF-8");                           // 不设中文会乱码
        objectMapper.writeValue(response.getWriter(),
                ResultUtils.error(ErrorCode.NOT_LOGIN_ERROR));            // 统一响应格式
    }
}