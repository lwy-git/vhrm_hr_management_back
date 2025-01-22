package com.itheima.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itheima.mapper.EmproleMapper;
import com.itheima.pojo.AssignRolesRequest;
import com.itheima.pojo.Emprole;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import com.itheima.service.EmproleService;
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
@RequestMapping("/emprole")
public class EmproleController {
    @Autowired
    private EmproleService emproleService;

    // 分配角色
    @PutMapping("/user/assignRoles")
    public Result update1(@RequestBody AssignRolesRequest request) {
        Integer id = request.getId();
        List<Integer> roleIds = request.getRoleIds();
        LambdaQueryWrapper<Emprole> emproleLambdaQueryWrapper = new LambdaQueryWrapper<>();
        emproleLambdaQueryWrapper.eq(Emprole::getEmpId, id);
        emproleService.remove(emproleLambdaQueryWrapper);
        ArrayList<Emprole> emproles = new ArrayList<>();
        for (Integer roleId : roleIds) {
            Emprole emprole = new Emprole();
            emprole.setEmpId(id);
            emprole.setRoleId(roleId);
            emproles.add(emprole);
        }

        emproleService.saveBatch(emproles);
        return Result.success("保存成功");
    }

}
