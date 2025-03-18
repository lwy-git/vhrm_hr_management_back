package com.itheima.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pojo.Dept;


/**
 * 部门管理
 */
public interface DeptService extends IService<Dept> {
    Integer findDepartmentIdByName(String departmentName);
}
