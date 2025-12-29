package com.myb.service;

import com.myb.pojo.ClassQueryParam;
import com.myb.pojo.Clazz;
import com.myb.pojo.PageResult;

import java.util.List;

public interface ClazzService {

    /* 班级分页查询 */
    PageResult<Clazz> pageSelectClass(ClassQueryParam classQueryParam);

    /* 添加新班级 */
    void addNewClazz(Clazz clazz);

    /* 根据id删除部门 */
    void deleteClazzById(Integer id);

    /* 根据id查询部门 -- 查询回显 */
    Clazz selectClazzById(Integer id);

    /* 根据id修改部门 */
    void updateClazzById(Clazz clazz);

    /* 查询所有班级 */
    List<Clazz> selectAllClazz();

}
