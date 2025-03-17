package com.itheima.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pojo.Permission;
import com.itheima.pojo.Result;;

public interface PermissionService extends IService<Permission> {
    Result<Page> selectPage(Page page,Integer enVisible);
}
