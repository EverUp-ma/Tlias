package com.myb.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 *封装各个班级学生人数统计
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClazzOption {
    private List clazzList;    // 班级信息
    private List dataList;   // 班级人数数据
}
