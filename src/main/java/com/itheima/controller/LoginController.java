package com.itheima.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpService;
import com.itheima.service.PermissionService;
import com.itheima.service.RolePermissionService;
import com.itheima.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.beans.BeanProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestController
public class LoginController {

    @Autowired
    private EmpService empService;

    @Autowired
    private RolePermissionService rolePermissionService;

    @Autowired
    private PermissionService permissionService;
    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("员工登录: {}", emp);  // 记录日志，输出登录的员工信息

        Emp e = empService.login(emp);  // 调用登录服务，验证员工信息
        EmpDTO empDTO = new EmpDTO();  // 创建EmpDTO对象，用于存储返回的数据

        // 创建Lambda查询包装器，用于查询角色权限与权限数据
        LambdaQueryWrapper<RolePermission> rolePermissionLambdaQueryWrapper = new LambdaQueryWrapper<>();
        LambdaQueryWrapper<Permission> permissionLambdaQueryWrapper = new LambdaQueryWrapper<>();

        // 获取所有权限列表
        List<Permission> list1 = permissionService.list();
        // 将权限列表转换为ID到权限代码的映射（权限ID -> 权限代码）
        Map<Integer, String> collect1 = list1.stream().collect(Collectors.toMap(Permission::getId, Permission::getCode));

        ArrayList<String> objects = new ArrayList<>();  // 用于存储该员工的权限代码

        // 判断员工登录是否成功
        if (e != null) {
            Map<String, Object> claims = new HashMap<>();  // 创建JWT的负载（claims），存储员工信息
            claims.put("id", e.getId());  // 将员工ID存入claims
            rolePermissionLambdaQueryWrapper.eq(RolePermission::getRoleId, e.getId());  // 设置查询条件：角色ID与员工ID匹配

            // 获取员工所有角色对应的权限列表
            List<RolePermission> list = rolePermissionService.list(rolePermissionLambdaQueryWrapper);

            // 提取权限ID并映射为权限代码
            List<Integer> collect = list.stream().map(RolePermission::getPermissionId).collect(Collectors.toList());
            for (Integer i : collect) {
                objects.add(collect1.get(i));  // 将权限代码添加到权限列表
            }

            claims.put("name", e.getName());  // 将员工姓名存入claims
            claims.put("username", e.getUsername());  // 将员工用户名存入claims

            // 生成JWT令牌（包含员工信息）
            String jwt = JwtUtils.generateJwt(claims);

            // 设置返回的EmpDTO对象：JWT令牌、员工信息和权限菜单
            empDTO.setJWT(jwt);
            empDTO.setEmp(e);
            empDTO.setMenus(objects);

            // 返回成功的结果，并将EmpDTO作为数据返回
            return Result.success(empDTO);
        }

        // 如果登录失败，返回错误信息
        return Result.error("用户名或密码错误");
    }
}
