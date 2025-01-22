package com.itheima.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pojo.Result;
import com.itheima.pojo.Role;
import com.itheima.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/role")
public class RoleController {
    @Autowired
    private RoleService roleService;

    @PostMapping("/add")
    public Result add(@RequestBody Role role) {
        roleService.save(role);
        return Result.success("成功");
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        roleService.removeById(id);
        return Result.success("成功");
    }

    @PutMapping("/put/{id}")
    public Result update(@PathVariable Long id, @RequestBody Role role) {
        // 校验 ID 是否匹配
        if (id == null) {
            return Result.error("请求的ID与数据中ID不一致");
        }

        // 更新操作
        boolean isUpdated = roleService.updateById(role);

        if (isUpdated) {
            return Result.success("成功");
        } else {
            return Result.error("更新失败");
        }
    }

    // 获取角色信息
    @GetMapping("/detail/{id}")
    public Result getRoleById(@PathVariable Long id) {
        // 根据 ID 查询角色信息
        Role role = roleService.getById(id);

        // 如果没有找到对应的角色信息，返回错误信息
        if (role == null) {
            return Result.error("未找到该角色信息");
        }

        // 返回成功的响应，包含角色信息
        return Result.success(role);
    }

    @GetMapping("/list")
    public Result<Page> page(Integer page, Integer pagesize) {
        Page page1 = new Page(page, pagesize);
        return roleService.selectPage(page1);
    }
    @GetMapping("/list/enabled")
    public Result<Page> page1(Integer page, Integer pagesize,Integer state) {
        Page page1 = new Page(page, pagesize);
        return roleService.selectPage1(page1,state);
    }

}
