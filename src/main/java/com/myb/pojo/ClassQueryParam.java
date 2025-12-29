package com.myb.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 用于优化班级分页查询所接受参数封装
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClassQueryParam {
    private String name;   // 班级名称
    @DateTimeFormat(pattern = "yyyy-MM-dd")      // Spring框架自带注解，规定前端传入的时间参数格式 例如：2025-08-04
    private LocalDate begin;   // 起始日期
    @DateTimeFormat(pattern = "yyyy-MM-dd")      // Spring框架自带注解，规定前端传入的时间参数格式 例如：2025-08-04
    private LocalDate end; // 结束日期
    private Integer page = 1;   // 分页查询页码
    private Integer pageSize = 5;  // 分页查询的每页记录数
}
