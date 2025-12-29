package com.myb.service;

import com.myb.pojo.ClazzOption;
import com.myb.pojo.JobOption;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


public interface reportService {
    /* 获取员工职位信息 */
    JobOption getEmpJobData();

    /* 统计员工性别数量 */
    List<Map<String,Object>> getEmpGenderData();

    /* 统计各班人数 */
    ClazzOption countStudentNumOfClazz();

    /* 统计学历人数 */
    List<Map<String,Object>> countStudentNumOfDegree();

}
