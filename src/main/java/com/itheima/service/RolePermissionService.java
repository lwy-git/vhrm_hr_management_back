package com.itheima.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pojo.RolePermission;

import java.util.List;

public interface RolePermissionService extends IService<RolePermission> {
    List<Integer> listPermissionIdsByRoleIds(List<Integer> roleIds);
}
