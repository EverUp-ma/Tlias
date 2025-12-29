package com.myb.controller;

import com.myb.pojo.Emp;
import com.myb.pojo.EmpQueryParam;
import com.myb.pojo.PageResult;
import com.myb.pojo.Result;
import com.myb.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 员工管理Controller
 * */

@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    /* 分页条件查询 */
    /*@GetMapping
    public Result pageSelect(@RequestParam(defaultValue = "1") Integer page,
                             @RequestParam(defaultValue = "10") Integer pageSize,
                             String name, Integer gender,
                             @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate begin,
                             @DateTimeFormat(pattern="yyyy-MM-dd") LocalDate end){
        PageResult<Emp> pageResult = empService.pageSelectByPageHelper(page,pageSize,name,gender,begin,end);
        return Result.success(pageResult);
    }*/

    /* 分页条件查询  --- 优化封装 */
    @GetMapping
    public Result pageSelect(EmpQueryParam empQueryParam){
        PageResult<Emp> pageResult = empService.pageSelectByPageHelper(empQueryParam);
        return Result.success(pageResult);
    }

    /* 增加新员工 */
    @PostMapping
    public Result addNewEmp(@RequestBody Emp emp){
        empService.addNewEmp(emp);
        return Result.success();
    }

    /* 根据员工id批量删除员工基本信息以及员工工作经历 */
    @DeleteMapping
    public Result deleteEmpByIds(@RequestParam List<Integer> ids){
        empService.deleteEmpByIds(ids);
        return Result.success();
    }

    /* 根据id查询员工基本信息以及工作经历 --- 用于修改员工信息时查询回显 */
    @GetMapping("/{id}")
    public Result selectEmpById(@PathVariable Integer id){
        Emp emp = empService.selectEmpById(id);
        return Result.success(emp);
    }

    /* 根据id修改员工信息 */
    @PutMapping
    public Result updateEmpById(@RequestBody Emp emp){
        empService.updateById(emp);
        return Result.success();
    }

    /* 查询所有员工  -- 用于修改班级或添加班级时的下拉框 */
    @GetMapping("/list")
    public  Result selectAllEmp(){
        List<Emp> emplist =  empService.selectAllEmp();
        return Result.success(emplist);
    }
}
