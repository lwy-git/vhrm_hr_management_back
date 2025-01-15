package com.itheima.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.anno.Log;
import com.itheima.pojo.Dept;
import com.itheima.pojo.Emp;
import com.itheima.pojo.PageBean;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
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

    @PostMapping("/user")
    public Result add(@RequestBody Emp emp) {
        empService.save(emp);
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
    //获取员工基本信息
    @GetMapping("/user/{id}")
    public Result getEmployeeById(@PathVariable Long id) {
        // 根据 ID 查询员工信息
        Emp emp = empService.getById(id);

        // 如果没有找到对应的员工，返回错误信息
        if (emp == null) {
            return Result.error("未找到该员工");
        }

        // 返回成功的响应，包含员工信息
        return Result.success(emp);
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
    public Result<Page> page(Integer page,Integer pagesize,String keyword){
        Page page1 = new Page(page, pagesize);
        return  empService.selectPage(page1,keyword);

    }


}





