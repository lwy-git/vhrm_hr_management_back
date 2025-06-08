package com.itheima.controller;

import com.alibaba.excel.EasyExcel;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.anno.Log;
import com.itheima.pojo.*;
import com.itheima.service.EmpService;
import com.itheima.service.EmproleService;
import com.itheima.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 员工管理Controller
 */
@Slf4j
@RestController
@RequestMapping("/sys")
public class EmpController {

    @Autowired
    private EmpService empService;
    @Autowired
    private EmproleService emproleService;
    @PostMapping("/user")
    public Result add(@RequestBody Emp emp) {
        empService.save(emp);
        // 新增员工后绑定员工角色
        Emprole employeeRole = new Emprole();
        employeeRole.setEmpId(emp.getId());
        employeeRole.setRoleId(4); // 员工角色ID为4

        emproleService.save(employeeRole);
        return Result.success("成功");
    }

    @DeleteMapping("/user/{id}")
    public Result delete(@PathVariable Long id) {
        empService.removeById(id);
        return Result.success("成功");
    }

    @PutMapping("/user/{id}")
    public Result update(@PathVariable Long id, @RequestBody Emp emp) {
        // 校验 ID 是否匹配
        if (id == null) {
            return Result.error("请求的ID与数据中ID不一致");
        }

        // 更新操作
        boolean isUpdated = empService.updateById(emp);

        if (isUpdated) {
            return Result.success("成功");
        } else {
            return Result.error("更新失败");
        }
    }
    @PutMapping("/user/updatePass/{id}")
    public Result updatePassword(@PathVariable Long id, @RequestBody UpdatePasswordRequest request) {
        // 1. 获取用户信息
        Emp emp = empService.getById(id);
        if (emp == null) {
            return Result.error("用户不存在");
        }
        // 2. 校验旧密码是否正确
        if (!emp.getPassword().equals(request.getOldPassword())) {
            return Result.error("旧密码不正确");
        }
        // 3. 校验新密码与确认密码是否一致
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            return Result.error("新密码与确认密码不一致");
        }
        // 4. 校验新密码是否符合要求（可以根据需要添加更多的密码验证规则）
        if (request.getNewPassword().length() < 6) {
            return Result.error("新密码长度必须大于6个字符");
        }
        // 5. 更新密码
        emp.setPassword(request.getNewPassword());

        boolean isUpdated = empService.updateById(emp);
        if (isUpdated) {
            return Result.success("密码更新成功");
        } else {
            return Result.error("密码更新失败");
        }
    }

    //获取员工基本信息
    @GetMapping("/user/{id}")
    public Result getEmployeeById(@PathVariable Long id) {
        // 根据 ID 查询员工信息
        Emp emp = empService.getById(id);
        JSONObject object = JSONObject.parseObject(JSONObject.toJSONString(emp));
        // 创建 LambdaQueryWrapper 来构造查询条件
        LambdaQueryWrapper<Emprole> emproleLambdaQueryWrapper = new LambdaQueryWrapper<>();
// 添加查询条件
        emproleLambdaQueryWrapper.eq(Emprole::getEmpId, id);

// 查询数据，假设是一个 List<Role>
        List<Emprole> roles = emproleService.list(emproleLambdaQueryWrapper);

// 提取 id 存入 roleIds 数组
        List<Integer> roleIds = roles.stream()
                .map(Emprole::getRoleId)  // 提取 Role 的 id
                .collect(Collectors.toList());

// 将 roleIds 放入 object 中
        object.put("roleIds", roleIds);
        // 如果没有找到对应的员工，返回错误信息
        if (object == null) {
            return Result.error("未找到该员工");
        }

        // 返回成功的响应，包含员工信息
        return Result.success(object);
    }


    //获取所有员工基本信息
    @GetMapping("/user/all")
    public Result getAllEmployees() {
        // 使用 MyBatis-Plus 的 list() 方法查询所有员工信息
        List<Emp> Employees = empService.list();

        // 如果没有找到员工，返回错误信息
        if (Employees == null) {
            return Result.error("未找到任何员工");
        }

        // 返回成功的响应，包含所有员工信息
        return Result.success(Employees);
    }

    @GetMapping("/user")
    public Result<Page> page(Integer page, Integer pagesize, String keyword) {
        Page page1 = new Page(page, pagesize);
        return empService.selectPage(page1, keyword);

    }
}





