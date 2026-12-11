package cn.com.laning.ticket.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Sheng-ticket API",
                version = "1.0.0",
                description = "企业内部服务工单平台接口文档"
        )
)
public class OpenApiConfig {
}
