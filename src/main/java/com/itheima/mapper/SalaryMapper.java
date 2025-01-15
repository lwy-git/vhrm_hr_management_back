package com.itheima.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pojo.Salary;
import org.apache.ibatis.annotations.Mapper;
/**
 * 工资管理
 */
@Mapper
public interface SalaryMapper extends BaseMapper<Salary> {
}
