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
