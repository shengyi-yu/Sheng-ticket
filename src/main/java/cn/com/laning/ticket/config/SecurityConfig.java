package cn.com.laning.ticket.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final RestAuthenticationEntryPoint authenticationEntryPoint;
    private final RestAccessDeniedHandler accessDeniedHandler;

    public SecurityConfig(RestAuthenticationEntryPoint authenticationEntryPoint,
                          RestAccessDeniedHandler accessDeniedHandler) {
        this.authenticationEntryPoint = authenticationEntryPoint;
        this.accessDeniedHandler = accessDeniedHandler;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // ① 授权规则：从上到下匹配，先命中的规则生效
                .authorizeHttpRequests(auth -> auth
                        // 免登录白名单；注意路径不要带 /api，context-path 已经被剥掉了
                        .requestMatchers("/health", "/auth/login","/auth/register",
                                "/doc.html", "/swagger-ui/**", "/v3/api-docs/**",
                                "/webjars/**", "/favicon.ico").permitAll()
                        // CORS 预检请求不带登录态，必须放行，否则前端跨域直接失败
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        // 其余接口一律要求登录
                        .anyRequest().authenticated())
                // ② 关掉框架自带的表单登录页和 Basic 认证——我们是 JSON 接口
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                // ③ 关 CSRF：前后端分离、会话 Cookie 已配 SameSite=Lax、无 HTML 表单提交
                .csrf(AbstractHttpConfigurer::disable)
                .securityContext(context -> context.requireExplicitSave(false))
                // ④ 未登录 / 无权限时，改用我们自己的 JSON 返回
                .exceptionHandling(handler -> handler
                        .authenticationEntryPoint(authenticationEntryPoint)
                        .accessDeniedHandler(accessDeniedHandler));
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}