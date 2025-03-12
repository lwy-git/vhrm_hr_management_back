package com.itheima.controller;

import com.itheima.pojo.Attendance;
import com.itheima.pojo.AttendanceConfig;
import com.itheima.pojo.Result;
import com.itheima.service.AttendanceConfigService;
import com.itheima.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

@RestController
@RequestMapping("/attendanceConfig")
public class AttendanceConfigController {

    @Autowired
    private AttendanceService attendanceService;
    @Autowired
    private AttendanceConfigService attendanceConfigService;
    @PostMapping("/updateAllAttendance")
    public Result updateAllAttendance(@RequestBody AttendanceConfig attendanceConfig) {
        // 获取前端传递的上班时间和下班时间
        String morningStartTime = attendanceConfig.getMorningStartTime();
        String afternoonEndTime = attendanceConfig.getAfternoonEndTime();
        // 查询并更新考勤配置表的数据
        AttendanceConfig existingConfig = attendanceConfigService.getById(1L);
        if (existingConfig == null) {
            // 如果没有找到配置，创建一个新的
            existingConfig = new AttendanceConfig();
            existingConfig.setMorningStartTime(morningStartTime);
            existingConfig.setAfternoonEndTime(afternoonEndTime);
            attendanceConfigService.save(existingConfig);  // 如果没有记录则保存新的配置
        } else {
            // 更新现有配置
            existingConfig.setMorningStartTime(morningStartTime);
            existingConfig.setAfternoonEndTime(afternoonEndTime);
            attendanceConfigService.updateById(existingConfig);  // 更新配置
        }
        // 查询数据库中所有员工的考勤记录
        List<Attendance> allAttendance = attendanceService.list();

        // 循环遍历所有员工的考勤记录
        for (Attendance att : allAttendance) {
            // 获取员工的签到时间和签退时间
            String checkinTime = att.getCheckinTime();
            String checkoutTime = att.getCheckoutTime();

            // 根据考勤记录和前端传来的上班时间、下班时间来计算考勤状态
            Integer status = calculateAttendanceStatus(morningStartTime, afternoonEndTime, checkinTime, checkoutTime);

            // 更新考勤状态
            att.setStatus(status);

            // 更新考勤记录
            attendanceService.updateById(att);  // 使用 updateById 来更新考勤记录
        }

        // 返回成功的响应
        return Result.success("所有员工的考勤状态已更新");
    }

    // 计算考勤状态的逻辑
    private Integer calculateAttendanceStatus(String morningStartTime, String afternoonEndTime, String checkinTime, String checkoutTime) {
        // 解析时间
        LocalTime morningStart = parseTime(morningStartTime);
        LocalTime afternoonEnd = parseTime(afternoonEndTime);
        LocalTime checkin = parseTime(checkinTime);
        LocalTime checkout = parseTime(checkoutTime);

        // 如果没有签到时间或者签退时间，视为缺卡
        if (checkin == null || checkout == null) {
            return 4; // 缺卡
        }

        // 判断迟到
        if (checkin.isAfter(morningStart)) {
            return 2; // 迟到
        }

        // 判断早退
        if (checkout.isBefore(afternoonEnd)) {
            return 3; // 早退
        }

        // 正常考勤
        return 1; // 正常
    }

    // 时间解析方法，带有异常处理
    private LocalTime parseTime(String timeStr) {
        try {
            if (timeStr != null) {
                return LocalTime.parse(timeStr);
            }
        } catch (DateTimeParseException e) {
            // 解析失败，返回 null
            return null;
        }
        return null;
    }

    // 查询当前考勤配置
    @GetMapping("/getAttendanceConfig")
    public Result getAttendanceConfig() {
        // 假设只有一条记录，根据 ID 查询
        AttendanceConfig config = attendanceConfigService.getById(1L); // 根据实际情况调整查询条件

        if (config == null) {
            return Result.error("考勤配置未找到");
        }

        // 返回成功响应
        return Result.success(config);
    }
}
