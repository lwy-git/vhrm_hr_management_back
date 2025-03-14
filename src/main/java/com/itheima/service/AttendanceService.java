package com.itheima.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pojo.Attendance;
import com.itheima.pojo.Result;

import java.util.List;

public interface AttendanceService extends IService<Attendance> {
    Result<Page> selectPage(Page page, String employeeName, Integer status);
    List<Attendance> getRecordsByEmployeeAndMonth(Integer employeeId, String month);
}
