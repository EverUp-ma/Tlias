package com.myb.controller;

import com.myb.pojo.ClassQueryParam;
import com.myb.pojo.Clazz;
import com.myb.pojo.PageResult;
import com.myb.pojo.Result;
import com.myb.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RequestMapping("clazzs")
@RestController
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    /* 分页查询所有班级 */
    @GetMapping
    public Result pageSelectClass(ClassQueryParam classQueryParam){
        PageResult<Clazz> pageResult = clazzService.pageSelectClass(classQueryParam);
        return Result.success(pageResult);
    }

    /* 新增班级 */
    @PostMapping
    public Result addNewClazz(@RequestBody Clazz clazz){
        clazzService.addNewClazz(clazz);
        return Result.success();
    }

    /* 根据id删除班级 */
    @DeleteMapping("/{id}")
    public Result deleteClazzById(@PathVariable Integer id){
        clazzService.deleteClazzById(id);
        return Result.success();
    }

    /* 根据id查询部门  -- 查询回显 */
    @GetMapping("/{id}")
    public Result selectClazzById(@PathVariable Integer id){
        Clazz clazz = clazzService.selectClazzById(id);
        return Result.success(clazz);
    }

    /* 根据id修改部门 */
    @PutMapping
    public Result updateClazzById(@RequestBody Clazz clazz){
        clazzService.updateClazzById(clazz);
        return Result.success();
    }

    /* 查询所有班级 */
    @GetMapping("/list")
    public Result selectAllClazz(){
        List<Clazz> clazzList = clazzService.selectAllClazz();
        return Result.success(clazzList);
    }
}
