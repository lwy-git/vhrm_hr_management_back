package com.itheima.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pojo.PageBean;
import com.itheima.pojo.Result;
import com.itheima.pojo.Salary;


/**
 * 工资管理
 */
public interface SalaryService extends IService<Salary> {
    Result<Page> selectPage(Page page, String keyWord);
    Result<Page> selectPage1(Page page,  Integer employeeId,String month);
}
