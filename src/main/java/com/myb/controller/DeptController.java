package com.myb.controller;


import com.myb.anno.Log;
import com.myb.pojo.Dept;
import com.myb.pojo.Result;
import com.myb.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller层，负责接受前端请求
 * 并调用Service层对数据进行处理，
 * 最后响应前端请求
 * */


@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    @Autowired
    DeptService deptService;

    /* 查询所有部门 */
    @GetMapping
    public Result list(){
        List<Dept> depts = deptService.SelectAllDept();
        return Result.success(depts);
    }

    /* 根据id查询部门 -- 查询回显 */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable("id")Integer deptId){
        Dept dept = deptService.getDeptById(deptId);
        return Result.success(dept);
    }

    /* 根据部门id修改部门 */
    @Log
    @PutMapping
    public Result update(@RequestBody Dept dept){
        deptService.updateDeptById(dept);
        return Result.success();
    }

    /* 添加部门 */
    @Log
    @PostMapping
    public Result add(@RequestBody Dept dept){
        deptService.addNewDept(dept);
        return Result.success();
    }

    /* 根据id删除部门 */
    @Log
    @DeleteMapping
    public Result delete(Integer id){
        deptService.deleteDeptByID(id);
        return Result.success();
    }
}
