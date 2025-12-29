package com.myb.service.impl;


import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.myb.mapper.studentMapper;
import com.myb.pojo.Clazz;
import com.myb.pojo.PageResult;
import com.myb.pojo.Student;
import com.myb.pojo.StudentQueryParam;
import com.myb.service.studentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class studentServiceImpl implements studentService {

    @Autowired
    private studentMapper studentMapper;

    /* 分页查询学生 */
    @Override
    public PageResult<Student> pageSelectStudent(StudentQueryParam studentQueryParam){
        /* 设置查询 */
        PageHelper.startPage(studentQueryParam.getPage(),studentQueryParam.getPageSize());
        /* 开始查询 */
        List<Student> students = studentMapper.pageSelect(studentQueryParam);
        /* 封装并返回查询结果 */
        Page<Student> p = (Page<Student>) students;
        return new PageResult<Student>(p.getTotal(),p.getResult());
    }

    /* 添加新学生 */
    @Override
    public void addNewStudent(Student student){
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.insertNewStudent(student);
    }

    /* 根据id查询学生 -- 查询回显 */
    @Override
    public Student selectStudentById(Integer id){
        return studentMapper.selectById(id);
    }

    /* 修改学生信息 */
    @Override
    public void updateStudent(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.updateStudent(student);
    }

    /* 批量删除学生 */
    @Override
    public void deleteStudentByIds(List<Integer> ids) {
        studentMapper.deleteStudentByIds(ids);
    }

    /* 学生违纪处理 */
    @Override
    public void studentViolation(Integer id,Integer score){
        LocalDateTime now = LocalDateTime.now();
        studentMapper.studentViolation(now,id,score);
    }

}
