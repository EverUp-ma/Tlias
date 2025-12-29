package com.myb.service.impl;

import com.myb.mapper.reportMapper;
import com.myb.pojo.ClazzOption;
import com.myb.pojo.JobOption;
import com.myb.service.reportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class reportServiceImpl implements reportService {

    @Autowired
    private reportMapper reportMapper;

    /* 获取员工职位信息 */
    @Override
    public JobOption getEmpJobData(){
        List<Map<String,Object>> empJobList = reportMapper.getNumOfJob();
        /* 提取并封装获取的职位以及职位人数 */
        List<Object> jobList = empJobList.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = empJobList.stream().map(dataMap -> dataMap.get("num")).toList();
        return new JobOption(jobList,dataList);
    }

    /* 统计员工性别数量 */
    @Override
    public List<Map<String,Object>> getEmpGenderData(){
        return reportMapper.getNumOfGender();
    }

    /* 统计各班人数 */
    @Override
    public ClazzOption countStudentNumOfClazz(){
        List<Map<String,Object>> studentList = reportMapper.countStudentNumOfClazz();
        List<Object> clazzList = studentList.stream().map(dataMap -> dataMap.get("clazz")).toList();
        List<Object> dataList = studentList.stream().map(dataMap -> dataMap.get("num")).toList();
        return new ClazzOption(clazzList,dataList);
    }

    /* 统计学历人数 */
    @Override
    public List<Map<String,Object>> countStudentNumOfDegree(){
        return reportMapper.countStudentNumOfDegree();
    }

}
