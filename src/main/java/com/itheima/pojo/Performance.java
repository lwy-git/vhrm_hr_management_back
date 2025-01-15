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
public class Performance implements Serializable {
    private static final long serialVersionUID=1L;
    @TableId(type= IdType.AUTO)
    private Integer id; //ID
    private Integer employeeId; //员工id
    private String employeeName; //员工名字
    private String department; //部门
    private String evaluationPeriod; //评估时间
    private Integer score; //评估分数
    private String level;//评估等级
    private String evaluator;//评估负责人
    private String comments;//评语
    private String createTime;//评估时间
}
