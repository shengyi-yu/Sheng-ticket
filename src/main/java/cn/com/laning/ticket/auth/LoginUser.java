package cn.com.laning.ticket.auth;

import cn.com.laning.ticket.model.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * 用户详情
 */
@Data
@AllArgsConstructor
public class LoginUser implements UserDetails {

    private User user;              // 你库里的实体（含密码哈希，但只在服务端内存里）
    private List<String> roles;     // 角色编码，角色表建好前传空

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // 框架规定：hasRole("ADMIN") 实际比的是 "ROLE_ADMIN"，所以这里要加前缀
        return roles.stream().map(r -> new SimpleGrantedAuthority("ROLE_" + r)).toList();
    }

    @Override public String getPassword() { return user.getUserPassword(); }
    @Override public String getUsername() { return user.getUserAccount(); }
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return user.getStatus() == null || user.getStatus() == 0; }
}