package com.myb.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 修改密码接收的参数类
 **/

@Data
@AllArgsConstructor
@NoArgsConstructor
public class updatePasswordParam {
    private Integer id;             // 修改密码的用户id
    private String username;        // 用户名称
    private String oldPassword;     // 旧密码
    private String newPassword;     // 新密码
}