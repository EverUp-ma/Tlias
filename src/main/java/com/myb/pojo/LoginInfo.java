package com.myb.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 封装登录结果
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginInfo {
    private Integer id;           // 登录用户id
    private String username;      // 名称
    private String name;          // 姓名
    private String image;         // 头像
    private String deptName;      // 部门名称
    private String token;         // 登录令牌
}
