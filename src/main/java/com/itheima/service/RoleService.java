package com.itheima.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pojo.Result;
import com.itheima.pojo.Role;

public interface RoleService extends IService<Role> {
    Result<Page> selectPage(Page page);
    Result<Page> selectPage1(Page page,Integer state);
}
