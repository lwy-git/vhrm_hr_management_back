package com.itheima.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.mapper.ApprovalMapper;
import com.itheima.mapper.AttendanceConfigMapper;
import com.itheima.pojo.Approval;
import com.itheima.pojo.AttendanceConfig;
import com.itheima.service.ApprovalService;
import com.itheima.service.AttendanceConfigService;
import org.springframework.stereotype.Service;

@Service
public class AttendanceConfigServiceImpl extends ServiceImpl<AttendanceConfigMapper, AttendanceConfig> implements AttendanceConfigService {
}
