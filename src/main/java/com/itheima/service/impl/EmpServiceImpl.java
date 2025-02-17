package com.itheima.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Emp;
import com.itheima.pojo.PageBean;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl extends ServiceImpl<EmpMapper, Emp> implements EmpService  {

    @Autowired
    private EmpMapper empMapper;

    @Override
    public Emp login(Emp emp) {
        LambdaQueryWrapper<Emp> empLambdaQueryWrapper = new LambdaQueryWrapper<>();
        empLambdaQueryWrapper.eq(Emp::getMobile,emp.getMobile())
                .eq(Emp::getPassword,emp.getPassword());
        Emp emp1 = empMapper.selectOne(empLambdaQueryWrapper);
        return emp1;
    }
    @Override
    // 通过用户 ID 或用户名获取用户信息
    public Emp getUserByIdOrUsername(Long userId, String username) {
        // 如果传入了用户 ID，则根据 ID 查询
        if (userId != null) {
            return this.getById(userId);  // 使用 MyBatis-Plus 提供的 getById 方法
        }
        // 如果传入了用户名，则根据用户名查询
        else if (username != null && !username.isEmpty()) {
            // 通过 wrapper 查询用户（使用 MyBatis-Plus 的条件构造器）
            return this.lambdaQuery()
                    .eq(Emp::getUsername, username)
                    .one();  // 使用 one() 方法获取唯一结果
        }
        return null;  // 如果都没有传入，返回 null 或抛出异常
    }
    @Override
    public Result<Page> selectPage(Page page, String keyWord) {
        // 创建LambdaQueryWrapper来构造查询条件
        LambdaQueryWrapper<Emp> empLambdaQueryWrapper = new LambdaQueryWrapper<>();

        // 进行模糊查询，查询条件是员工姓名
        if (StringUtils.isNotBlank(keyWord)) {
            empLambdaQueryWrapper.like(Emp::getUsername, keyWord);
        }
        // 调用Mapper的selectPage方法进行分页查询
        Page page1 = empMapper.selectPage(page, empLambdaQueryWrapper);
        return Result.success(page1);
    }


}
