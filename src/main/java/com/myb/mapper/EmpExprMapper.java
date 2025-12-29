package com.myb.mapper;


import com.myb.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 操作员工工作经历
 * */

@Mapper
public interface EmpExprMapper {

    /*================================== 添加新员工 ——> 保存员工工作经历 ==================================*/
    void batchInsertEmpExpr(List<EmpExpr> exprList);

    /*================================== 删除新员工 ——> 删除员工工作经历 ==================================*/
    void deleteEmpExprByEmpIds(List<Integer> empIds);
}
