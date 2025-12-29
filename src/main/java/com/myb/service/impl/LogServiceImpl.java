package com.myb.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.myb.mapper.LogMapper;
import com.myb.pojo.LogQueryParam;
import com.myb.pojo.OperateLog;
import com.myb.pojo.PageResult;
import com.myb.pojo.Student;
import com.myb.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogServiceImpl implements LogService {

    @Autowired
    private LogMapper logMapper;

    /* 分页查询日志 */
    @Override
    public PageResult<OperateLog> pageSelect(LogQueryParam logQueryParam){
        /* 设置查询 */
        PageHelper.startPage(logQueryParam.getPage(),logQueryParam.getPageSize());
        /* 开始查询 */
        List<OperateLog> logs = logMapper.pageSelect(logQueryParam);
        /* 封装并返回查询结果 */
        Page<OperateLog> p = (Page<OperateLog>) logs;
        return new PageResult<>(p.getTotal(), p.getResult());
    }



}
