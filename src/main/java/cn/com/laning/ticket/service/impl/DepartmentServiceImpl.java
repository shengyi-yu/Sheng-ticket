package cn.com.laning.ticket.service.impl;

import cn.com.laning.ticket.mapper.DepartmentMapper;
import cn.com.laning.ticket.model.entity.Department;
import cn.com.laning.ticket.service.DepartmentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department>
    implements DepartmentService {

}
