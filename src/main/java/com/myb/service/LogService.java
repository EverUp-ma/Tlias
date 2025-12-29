package com.myb.service;


import com.myb.pojo.LogQueryParam;
import com.myb.pojo.OperateLog;
import com.myb.pojo.PageResult;

public interface LogService {
    /* 分页查询日志 */
    PageResult<OperateLog> pageSelect(LogQueryParam logQueryParam);

}
