package com.myb.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;


/**
 * 如果Controller层接受的参数过多，而且未来可能持续增加，会使得方法变得难以维护，
 * 因此将多个请求参数封装为一个实体类
 * */

/* 员工分页条件查询参数封装 */
@Data
public class EmpQueryParam {
    private Integer page = 1;
    private Integer pageSize = 5;
    private String name;
    private Integer gender;
    @DateTimeFormat(pattern = "yyyy-MM-dd")      // Spring框架自带注解，规定前端传入的时间参数格式 例如：2025-08-04
    private LocalDate begin;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;

}
