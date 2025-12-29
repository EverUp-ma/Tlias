package com.myb.controller;


import com.myb.pojo.*;
import com.myb.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/log")
@RestController
public class LogController {

    @Autowired
    private LogService logService;

    /* 请求所有操作日志 */
    @GetMapping("/page")
    public Result pageSelectLog(LogQueryParam logQueryParam){
        PageResult<OperateLog> pageResult = logService.pageSelect(logQueryParam);
        return Result.success(pageResult);
    }

}
