package com.myb.service;

import com.myb.pojo.Emp;
import com.myb.pojo.EmpQueryParam;
import com.myb.pojo.PageResult;
import com.myb.pojo.Result;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 处理员工信息的业务逻辑，包括员工基本信息以及工作经历
 * */


public interface EmpService {

    /* 分页条件查询 */
    PageResult<Emp> pageSelect(Integer page, Integer pageSize);
    /*PageResult<Emp> pageSelectByPageHelper(Integer page, Integer pageSize, String name, Integer gender,
                                           LocalDate begin, LocalDate end);*/
    /* 分页条件查询  --- 优化封装 */
    PageResult<Emp> pageSelectByPageHelper(EmpQueryParam empQueryParam);

    /* 添加新员工 */
    void addNewEmp(Emp emp);

    /* 根据员工id批量删除员工基本信息以及员工工作经历 */
    void deleteEmpByIds(List<Integer> ids);

    /* 根据id查询员工基本信息以及工作经历 --- 用于修改员工信息时查询会显 */
    Emp selectEmpById(Integer id);

    /* 根据id修改员工数据 */
    void updateById(Emp emp);

    /* 查询所有员工 */
    List<Emp>  selectAllEmp();
}
