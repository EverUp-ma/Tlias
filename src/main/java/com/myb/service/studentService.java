package com.myb.service;

import com.myb.pojo.PageResult;
import com.myb.pojo.Student;
import com.myb.pojo.StudentQueryParam;

import java.util.List;

public interface studentService {
    /* 分页查询学生 */
    PageResult<Student> pageSelectStudent(StudentQueryParam studentQueryParam);

    /* 添加新学生 */
    void addNewStudent(Student student);

    /* 根据id查询学生 -- 查询回显 */
    Student selectStudentById(Integer id);

    /* 修改学生信息 */
    void updateStudent(Student student);

    /* 批量删除学生 */
    void deleteStudentByIds(List<Integer> ids);

    /* 学生违纪处理 */
    void studentViolation(Integer id,Integer score);

}
