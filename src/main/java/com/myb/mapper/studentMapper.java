package com.myb.mapper;


import com.myb.pojo.PageResult;
import com.myb.pojo.Student;
import com.myb.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface studentMapper {

    /* 分页查询 */
    List<Student> pageSelect(StudentQueryParam studentQueryParam);

    /* 添加新学生 */
    void insertNewStudent(Student student);

    /* 根据id查询学生 -- 查询回显 */
    @Select("select * from student where id = #{id}")
    Student selectById(Integer id);

    /* 修改学生信息 */
    void updateStudent(Student student);

    /* 批量删除学生 */
    void deleteStudentByIds(List<Integer> ids);

    /* 学生违纪处理 */
    void studentViolation(LocalDateTime now, Integer id, Integer score);
}
