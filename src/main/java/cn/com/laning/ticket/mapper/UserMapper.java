package cn.com.laning.ticket.mapper;

import cn.com.laning.ticket.model.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UserMapper extends BaseMapper<User> {

    @Select("""
            SELECT r.roleCode FROM user_role ur
            JOIN `role` r ON r.id = ur.roleId
            WHERE ur.userId = #{userId} AND r.isDelete = 0
            """)
    List<String> selectRoleCodesByUserId(@Param("userId") Long userId);

}
