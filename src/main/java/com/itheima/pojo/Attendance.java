package com.itheima.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Attendance implements Serializable {
    private static final long serialVersionUID=1L;
    @TableId(type= IdType.AUTO)
    private Integer id; //ID
    private String employeeName; //员工名称
    private Integer employeeId; //员工id
    private String attendanceDate; //考勤日期
    private String checkinTime; //签到时间
    private String checkoutTime; //签退时间
    private Integer status;//考勤状态1正常2迟到3早退4旷工5外勤6请假
    private String remark;//考勤描述
}
