package com.myb.mapper;

import com.myb.pojo.LogQueryParam;
import com.myb.pojo.OperateLog;
import com.myb.pojo.PageResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LogMapper {

    @Select("select ol.*, e.name as operateEmpName from operate_log ol left join emp e " +
            "on ol.operate_emp_id = e.id order by operate_time desc ")
    List<OperateLog> pageSelect(LogQueryParam logQueryParam);
}
