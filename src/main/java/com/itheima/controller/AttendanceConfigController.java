package com.itheima.controller;

import com.itheima.pojo.Attendance;
import com.itheima.pojo.AttendanceConfig;
import com.itheima.pojo.Result;
import com.itheima.service.AttendanceConfigService;
import com.itheima.service.AttendanceService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.stream.Collectors;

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

        // 如果没有签到时间或者签退时间，视为旷工
        if (checkin == null || checkout == null) {
            return 4; // 旷工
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
    @GetMapping("/getAttendanceConfigList")
    public Result getAttendanceConfigList() {
        List<AttendanceConfig> configList = attendanceConfigService.list(); // 获取所有考勤配置数据
        return Result.success(configList); // 直接返回实体列表，不需要手动映射
    }

    @PostMapping("/updateAttendanceConfig")
    public Result updateAttendanceConfig(@RequestBody List<AttendanceConfig> updatedConfigs) {
        // 用于统计更新成功的考勤配置数量
        int successCount = 0;
        // 遍历前端传来的考勤配置对象数组
        for (AttendanceConfig updatedConfig : updatedConfigs) {
            // 根据考勤配置对象中的id，从数据库中查询现有的考勤配置
            AttendanceConfig existingConfig = attendanceConfigService.getById(updatedConfig.getId());
            // 如果从数据库中未查询到对应的考勤配置，则跳过本次循环，不进行后续更新操作
            if (existingConfig == null) {
                continue;
            }

            // 使用 BeanUtils 的 copyProperties 方法，将前端传来的更新后的考勤配置对象的属性值
            // 复制到从数据库中查询出的现有考勤配置对象上，排除id属性，避免覆盖
            BeanUtils.copyProperties(updatedConfig, existingConfig, "id");

            // 调用服务层方法，将更新后的考勤配置对象更新到数据库中
            boolean updateSuccess = attendanceConfigService.updateById(existingConfig);
            // 如果更新成功，将成功计数加1
            if (updateSuccess) {
                successCount++;
            }
        }

        // 根据更新成功的数量返回不同的结果信息
        if (successCount == updatedConfigs.size()) {
            return Result.success("考勤配置全部更新成功");
        } else if (successCount > 0) {
            return Result.success("部分考勤配置更新成功，成功更新数量：" + successCount);
        } else {
            return Result.error("考勤配置更新失败");
        }
    }

}
