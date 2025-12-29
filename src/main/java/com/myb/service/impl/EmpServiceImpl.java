package com.myb.service.impl;


import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.myb.mapper.EmpExprMapper;
import com.myb.mapper.EmpMapper;
import com.myb.pojo.Emp;
import com.myb.pojo.EmpExpr;
import com.myb.pojo.EmpQueryParam;
import com.myb.pojo.PageResult;
import com.myb.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    /*================================== 分页查询原始方法具体实现 ==================================*/
    @Override
    public PageResult<Emp> pageSelect(Integer page,Integer pageSize){
        // 1、查询总记录数
        Long total = empMapper.getTotalRecords();
        // 2、查询分页查询结果列表
        Integer start = (page - 1) * pageSize;
        List<Emp> rows = empMapper.getEmpLimit(start,pageSize);
        // 3、封装并返回结果 PageResult
        return new PageResult<Emp>(total,rows);
    }

    /*================================== 分页查询PageHelper具体实现 ==================================*/
    /*@Override
    public PageResult<Emp> pageSelectByPageHelper(Integer page, Integer pageSize, String name, Integer gender,
                                                  LocalDate begin, LocalDate end){
        // 设置分页参数
        PageHelper.startPage(page,pageSize);
        // 执行查询
        List<Emp> empList = empMapper.getEmpLimitByPageHelper(name,gender,begin,end );
        // 解析查询结果并封装、返回
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }*/

    /* 分页条件查询  --- 优化封装 */
    @Override
    public PageResult<Emp> pageSelectByPageHelper(EmpQueryParam empQueryParam){
        // 设置分页参数
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());

        // 执行查询
        List<Emp> empList = empMapper.getEmpLimitByPageHelper(empQueryParam);

        // 解析查询结果并封装、返回
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }


    /*================================== 添加新员工具体实现 ==================================*/
    // 对该方法启用MySQL事务管理，只有当两句SQL语句都运行成功才提交数据，反之则回滚
    @Transactional (rollbackFor = {Exception.class})
    /*
    * 常见属性参数：
    * rollBackFor：控制当出现何种异常类型时触发事物回滚
    *   rollbackFor = {Exception.class}：出现任意异常都回滚
    * propagation:事务传播行为，当一个事物方法被另一个事物方法调用时，这个事物方法的事务控制方式
    *   REQUIRED：[默认值] 需要事物，如果调用方有事物则加入，没有则创建事物
    *   REQUIRES_NEW：需要事物，无论调用方有无事物都创建事物
    * */
    @Override
    public void addNewEmp(Emp emp){
        /* 1、补全入职时间以及最后修改时间 */
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());

        /* 2、向员工表内插入员工基本信息 */
        empMapper.insertNewEmp(emp);

        /* 3、将员工的工作经历插入表中 */
        List<EmpExpr> empExprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(empExprList)){
            /* 遍历集合将获取的员工主键赋值给工作经历表中的empId */
            empExprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.batchInsertEmpExpr(empExprList);
        }
    }


    /* 根据员工id批量删除员工基本信息以及员工工作经历 */
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void deleteEmpByIds(List<Integer> ids){
        // 1、删除员工基本信息
        empMapper.deleteByIds(ids);
        // 2、删除员工工作经历
        empExprMapper.deleteEmpExprByEmpIds(ids);
    }

    /* 根据id查询员工基本信息以及工作经历 --- 用于修改员工信息时查询会显 */
    @Override
    public Emp selectEmpById(Integer id){
        return empMapper.selectEmpById(id);
    }

    /* 根据id修改员工数据 */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateById(Emp emp){
        // 1、修改员工基本信息
        // 1.1 更新最后修改日期
        emp.setUpdateTime(LocalDateTime.now());
        // 1.2 调用mapper接口进行更新操作
        empMapper.updateById(emp);

        /*
        * 修改员工工作经历遵循先删除后插入原则，先将表内关于该员工的
        * 工作经历全部删除，再将前端传回的工作经历全部插入表中，保证
        * 创建时间没有改变的同时修改数据。顺序为：
        * 查询回显阶段：前端查询数据并存储数据;
        * 前端修改阶段：前端对数据进行修改并回传;
        * 后端删除阶段：删除所有员工工作经历；
        * 后端插入阶段：后端将前端传回的数据存入数据库。
        */
        //2、修改员工工作经历
        // 2.1 删除所有员工经历
        empExprMapper.deleteEmpExprByEmpIds(Collections.singletonList(emp.getId()));
        // 2.2 再将前端传回的员工工作经历批量插入表中
        List<EmpExpr> empExprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(empExprList)){
            /* 遍历集合将获取的员工主键赋值给工作经历表中的empId */
            empExprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.batchInsertEmpExpr(empExprList);
        }
    }

    /* 查询所有员工 */
    @Override
    public List<Emp> selectAllEmp(){
        return empMapper.selectAllEmp();
    }

}
