package cn.com.laning.ticket;


import cn.com.laning.ticket.mapper.UserMapper;
import cn.com.laning.ticket.model.entity.Department;
import cn.com.laning.ticket.model.entity.User;
import cn.com.laning.ticket.service.DepartmentService;
import cn.com.laning.ticket.service.UserService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class OrganizationMapperTest {

    @Resource
    private UserService userService;

    @Resource
    private UserMapper userMapper;

    @Resource
    private DepartmentService departmentService;



    @Test
    void addUser(){
        Department department = new Department();
        department.setDepartmentCode("IT");
        department.setDepartmentName("信息技术部");
        departmentService.save(department);

        User user = new User();
        user.setUserAccount("laning");
        user.setUserName("张三");
        user.setUserPassword("测试用哈希值");
        user.setDepartmentId(department.getId());

        assertTrue(userService.save(user));
        assertNotNull(user.getId());

        userService.save(user);
    }


}
