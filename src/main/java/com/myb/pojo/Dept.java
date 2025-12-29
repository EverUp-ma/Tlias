package com.myb.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 部门类   --- Department
 * */
@Data                  // 创建set、get方法
@AllArgsConstructor    // 为所有变量创建有参构造函数
@NoArgsConstructor     // 创建无参构造函数
public class Dept {
    private Integer id;   // 部门id
    private String name;   // 部门名称
    private LocalDateTime createTime;  // 创建部门时间
    private LocalDateTime updateTime;  // 最后修改部门时间
}