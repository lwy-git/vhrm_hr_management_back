package com.itheima.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pojo.Performance;
import com.itheima.pojo.Result;

public interface PerformanceService extends IService<Performance> {
    Result<Page> selectPage(Page page, String employeeName,Integer employeeId,String period,String level );
}
