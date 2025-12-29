package com.myb.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 封装分页查询的查询结果
 * 采用泛型定义列表，可适用于多种查询
 * */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResult<T> {
    private Long total;            // 总记录数
    private List<T> rows;          // 分页查询结果
}
