package com.itheima.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pojo.Approval;
import com.itheima.pojo.Result;

public interface ApprovalService extends IService<Approval> {
    Result<Page> selectPage(Page page, String applicant, String type, String status, Integer applicantId );
}
