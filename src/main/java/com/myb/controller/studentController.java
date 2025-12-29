package com.myb.controller;

import com.myb.pojo.PageResult;
import com.myb.pojo.Result;
import com.myb.pojo.Student;
import com.myb.pojo.StudentQueryParam;
import com.myb.service.studentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RequestMapping("/students")
@RestController
public class studentController {

    @Autowired
    private studentService studentService;

    /* 分页查询学生 */
    @GetMapping
    public Result pageSelectStudent(StudentQueryParam studentQueryParam){
        PageResult<Student> pageResult = studentService.pageSelectStudent(studentQueryParam);
        return Result.success(pageResult);
    }

    /* 添加学员 */
    @PostMapping
    public Result AddNewStudent(@RequestBody Student student){
        studentService.addNewStudent(student);
        return Result.success();
    }

    /* 根据id查询学生 -- 查询回显 */
    @GetMapping("/{id}")
    public Result selectStudentById(@PathVariable Integer id){
        Student student = studentService.selectStudentById(id);
        return Result.success(student);
    }

    /* 修改学生信息 */
    @PutMapping
    public Result updateStudent(@RequestBody Student student){
        studentService.updateStudent(student);
        return Result.success();
    }

    /* 批量删除学生 */
    @DeleteMapping("/{ids}")
    public Result deleteStudentByIds(@PathVariable List<Integer> ids){
        log.info("删除员工：{}", ids);
        studentService.deleteStudentByIds(ids);
        return Result.success();
    }

    /* 学生违纪处理 */
    @PutMapping("/violation/{id}/{score}")
    public Result studentViolation(@PathVariable Integer id, @PathVariable Integer score){
        studentService.studentViolation(id,score);
        return Result.success();
    }
}
