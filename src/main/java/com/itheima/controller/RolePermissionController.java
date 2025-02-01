package com.itheima.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itheima.pojo.AssignPermissionsRequest;
import com.itheima.pojo.Result;
import com.itheima.pojo.RolePermission;
import com.itheima.service.EmproleService;
import com.itheima.service.RolePermissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/rolePermission")
public class RolePermissionController {
    @Autowired
    private RolePermissionService rolePermissionService;

    // 分配权限
    @PutMapping("/role/assignPermissions")
    public Result updatePermissions(@RequestBody AssignPermissionsRequest request) {
        Integer roleId = request.getId();
        List<Integer> permIds = request.getPermIds();

        // 先删除该角色原有的所有权限
        LambdaQueryWrapper<RolePermission> rolepermLambdaQueryWrapper = new LambdaQueryWrapper<>();
        rolepermLambdaQueryWrapper.eq(RolePermission::getRoleId, roleId);
        rolePermissionService.remove(rolepermLambdaQueryWrapper);

        // 构造新的权限分配
        ArrayList<RolePermission> roleperms = new ArrayList<>();
        for (Integer permId : permIds) {
            RolePermission roleperm = new RolePermission();
            roleperm.setRoleId(roleId);
            roleperm.setPermissionId(permId);
            roleperms.add(roleperm);
        }

        // 保存新的权限分配
        rolePermissionService.saveBatch(roleperms);

        // 返回成功的响应
        return Result.success("权限分配成功");
    }

}
