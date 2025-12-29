package com.myb.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 员工实体类  ---- Employee
 * */
@Data                  // 创建set、get方法
@AllArgsConstructor    // 为所有变量创建有参构造函数
@NoArgsConstructor     // 创建无参构造函数
public class Emp {

    /* 员工基本属性 */
    private Integer id;                     //ID,主键
    private String username;                //用户名
    private String password;                //密码
    private String name;                    //姓名
    private Integer gender;                 //性别, 1:男, 2:女
    private String phone;                   //手机号
    private Integer job;                    //职位, 1:班主任,2:讲师,3:学工主管,4:教研主管,5:咨询师
    private Integer salary;                 //薪资
    private String image;                   //头像
    private LocalDate entryDate;            //入职日期
    private Integer deptId;                 //关联的部门ID
    private LocalDateTime createTime;       //创建时间
    private LocalDateTime updateTime;       //修改时间

    /* 新增变量，便于接受前端参数以及返回查询数据  */
    private String deptName;     // 部门名称  ——> 用于员工分页条件查询返回数据
    private List<EmpExpr> exprList;     // 员工工作经历 ——> 用于接受增加员工时前端返回的json数据中的exprList部分
}
