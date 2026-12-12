package cn.com.laning.ticket.service.impl;

import cn.com.laning.ticket.auth.LoginUser;
import cn.com.laning.ticket.mapper.UserMapper;
import cn.com.laning.ticket.model.entity.User;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * Spring Security 在认证过程中按账号加载用户。
 * 只在「登录」时被框架回调一次，这里不负责比对密码。
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserMapper userMapper;

    public UserDetailsServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * @param account 用户在登录框里输入的账号
     * @return 包装成框架认识的 UserDetails；密码校验由框架随后完成
     * @throws UsernameNotFoundException 账号不存在
     */
    @Override
    public UserDetails loadUserByUsername(String account) throws UsernameNotFoundException {
        // @TableLogic 会自动追加 is_delete = 0，已删除的用户查不到
        User user = userMapper.selectOne(
                Wrappers.<User>lambdaQuery().eq(User::getUserAccount, account));

        if (user == null) {
            // 必须抛异常而不是返回 null，否则框架会当作内部错误
            throw new UsernameNotFoundException("账号或密码错误");
        }
        List<String> roleCodes = userMapper.selectRoleCodesByUserId(user.getId());
        // 角色表尚未建立，先传空列表；建好后在这里查角色编码
        return new LoginUser(user, roleCodes);
    }
}
