package com.itheima.pojo;

import java.util.List;

public class AssignPermissionsRequest {
    private Integer id;           // 用于存储角色或用户的ID
    private List<Integer> permIds; // 用于存储权限ID的列表

    // Getter 和 Setter 方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public List<Integer> getPermIds() {
        return permIds;
    }

    public void setPermIds(List<Integer> permIds) {
        this.permIds = permIds;
    }
}
