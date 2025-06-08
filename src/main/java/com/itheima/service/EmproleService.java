package com.itheima.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pojo.Emprole;

import java.util.List;

public interface EmproleService extends IService<Emprole> {
    List<Integer> listRoleIdsByEmployeeId(Integer employeeId);
}
