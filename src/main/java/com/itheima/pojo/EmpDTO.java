package com.itheima.pojo;

import lombok.Data;

import java.util.List;
@Data
public class EmpDTO{
    List<String> menus;
    String JWT;
    Emp emp;
    List<Integer> roleIds;
}
