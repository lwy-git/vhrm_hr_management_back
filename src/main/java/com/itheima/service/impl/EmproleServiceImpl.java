package com.itheima.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.itheima.mapper.EmproleMapper;
import com.itheima.pojo.AssignRolesRequest;
import com.itheima.pojo.Emprole;
import com.itheima.pojo.Result;
import com.itheima.service.EmproleService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmproleServiceImpl extends ServiceImpl<EmproleMapper, Emprole> implements EmproleService {

}
