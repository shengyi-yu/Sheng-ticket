package cn.com.laning.ticket.service.impl;

import cn.com.laning.ticket.auth.LoginUser;
import cn.com.laning.ticket.exception.BusinessException;
import cn.com.laning.ticket.exception.ErrorCode;
import cn.com.laning.ticket.mapper.RoleMapper;
import cn.com.laning.ticket.mapper.UserMapper;
import cn.com.laning.ticket.mapper.UserRoleMapper;
import cn.com.laning.ticket.model.dto.UserRegisterRequest;
import cn.com.laning.ticket.model.entity.Role;
import cn.com.laning.ticket.model.entity.User;
import cn.com.laning.ticket.model.entity.UserRole;
import cn.com.laning.ticket.model.vo.LoginUserVO;
import cn.com.laning.ticket.service.DepartmentService;
import cn.com.laning.ticket.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;

import lombok.Data;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import cn.hutool.core.util.StrUtil;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService {


    @Resource
    private RoleMapper roleMapper;

    @Resource
    private UserRoleMapper userRoleMapper;

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final DepartmentService departmentService;

    public UserServiceImpl(AuthenticationManager authenticationManager,
                           PasswordEncoder passwordEncoder,
                           DepartmentService departmentService) {
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.departmentService = departmentService;
    }
    /**
     * 登录
     * @param userAccount 账号
     * @param userPassword 密码
     * @param request 请求
     * @return
     */
    @Override
    public LoginUserVO login(String userAccount, String userPassword, HttpServletRequest request) {
        if(StrUtil.hasBlank(userAccount, userPassword)){
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "参数为空");
        }
        Authentication authentication;
        try {
            // 这一句 = 查库 + BCrypt 比对 + 判断禁用 + 组装认证
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userAccount, userPassword));
        } catch (DisabledException e) {
            throw new BusinessException(ErrorCode.FORBIDDEN_ERROR, "账号已被禁用");
        } catch (AuthenticationException e) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "账号或密码错误");
        }
        SecurityContextHolder.getContext().setAuthentication(authentication);
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        return toVO(loginUser);
    }

    private LoginUserVO toVO(LoginUser loginUser) {
        User user = loginUser.getUser();
        LoginUserVO vo = new LoginUserVO();
        vo.setId(user.getId());
        vo.setUserAccount(user.getUserAccount());
        vo.setUserName(user.getUserName());
        vo.setUserAvatar(user.getUserAvatar());
        vo.setDepartmentId(user.getDepartmentId());
        vo.setRoles(loginUser.getRoles());
        return vo;
    }


    /**
     * 注册用户
     * @param request
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long register(UserRegisterRequest request) {
        if(!request.getUserPassword().equals(request.getCheckPassword())){
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "两次密码不同");
        }
        // 检验账号是否重复
        long count = lambdaQuery().eq(User::getUserAccount, request.getUserAccount()).count();
        if(count > 0){
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "账号已存在");
        }
        //判断部门是否存在
        if(departmentService.getById(request.getDepartmentId()) == null){
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "部门不存在");
        }

        User user = new User();
        user.setUserAccount(request.getUserAccount());
        user.setUserPassword(passwordEncoder.encode(request.getUserPassword()));
        user.setUserName(request.getUserName());
        user.setDepartmentId(request.getDepartmentId());

        try{
            if(!save(user)){
                throw new BusinessException(ErrorCode.OPERATION_ERROR, "注册失败");
            }
        }catch (DuplicateKeyException e){
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "账号已存在");
        }
        
        Role defaultRole = roleMapper.selectOne(
                new LambdaQueryWrapper<Role>().eq(Role::getRoleCode, "USER"));
        if (defaultRole == null) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "系统缺少默认角色配置");
        }

        UserRole userRole = new UserRole();
        userRole.setUserId(user.getId());
        userRole.setRoleId(defaultRole.getId());
        userRoleMapper.insert(userRole);

        return user.getId();
    }


    /**
     * 获取当前登录用户
     * @return
     */
    @Override
    public LoginUserVO getLoginUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof LoginUser)) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR);
        }
        return toVO((LoginUser) authentication.getPrincipal());
    }

}
