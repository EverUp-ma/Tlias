package com.myb.controller;

import com.myb.pojo.ClazzOption;
import com.myb.pojo.JobOption;
import com.myb.pojo.Result;
import com.myb.service.reportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/report")
@RestController
public class reportController {

    @Autowired
    private reportService reportService;

    /* 统计各个职位人数信息 */
    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    /* 统计各个职位人数信息 */
    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        List<Map<String,Object>> genderList = reportService.getEmpGenderData();
        return Result.success(genderList);
    }

    /* 统计班级人数 */
    @GetMapping("/studentCountData")
    public Result countStudentNumOfClazz(){
        ClazzOption clazzOption = reportService.countStudentNumOfClazz();
        return Result.success(clazzOption);
    }

    /* 学历人数统计 */
    @GetMapping("/studentDegreeData")
    public Result studentDegreeData(){
        List<Map<String,Object>> degreeList = reportService.countStudentNumOfDegree();
        return Result.success(degreeList);
    }


}
