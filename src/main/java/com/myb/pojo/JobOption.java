package com.myb.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 该类用于封装统计员工职位数据信息
 **/


@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobOption {
    private List jobList;    // 职位信息
    private List dataList;   // 职位数据
}
