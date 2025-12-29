package com.myb.mapper;

import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

@Mapper

public interface reportMapper {
    /* 计算职位信息 */
    @MapKey("pos")
    List<Map<String,Object>> getNumOfJob();

    /* 统计性别数量 */
    @MapKey("name")
    List<Map<String,Object>> getNumOfGender();

    /* 统计各班人数 */
    @MapKey("clazz")
    List<Map<String,Object>> countStudentNumOfClazz();

    /* 统计学历人数 */
    @MapKey("degree")
    List<Map<String,Object>> countStudentNumOfDegree();
}