package com.myb.service.impl;

import com.myb.mapper.deptMapper;
import com.myb.pojo.Dept;
import com.myb.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    deptMapper deptMapper;

    /* 查询所有部门 */
    @Override
    public List<Dept> SelectAllDept(){
        return deptMapper.SelectAllDept();
    }

    /* 根据id查询部门 */
    @Override
    public Dept getDeptById(Integer id){
        return deptMapper.getDeptById(id);
    }

    /* 根据id修改部门 */
    @Override
    public void updateDeptById(Dept dept){
        deptMapper.updateDeptById(dept);
    }

    /* 添加新部门 */
    @Override
    public  void addNewDept(Dept dept){
        /* 为新添加的部门添加创建时间以及最后修改时间 */
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        /* 调用mapper层将新部门存入数据库中 */
        deptMapper.addNewDept(dept);
    }

    /* 根据id删除部门 */
    @Override
    public void deleteDeptByID(Integer id){
        deptMapper.deleteDeptByID(id);
    }
}
