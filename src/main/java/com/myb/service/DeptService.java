package com.myb.service;


import com.myb.pojo.Dept;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 调用Mapper层完成复杂的业务逻辑
 * */


public interface DeptService {

    /* 查询所有部门 */
    List<Dept> SelectAllDept();

    /* 根据id查询部门 */
    Dept getDeptById(Integer id);

    /* 根据id修改部门 */
    void updateDeptById(Dept dept);

    /* 添加新数据 */
    void addNewDept(Dept dept);

    /* 根据id删除部门 */
    void deleteDeptByID(Integer id);
}
