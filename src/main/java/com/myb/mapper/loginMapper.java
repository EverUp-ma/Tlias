package com.myb.mapper;

import com.myb.pojo.Emp;
import com.myb.pojo.updatePasswordParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface loginMapper {

    /* 登录 */
    /* 用户名称唯一、密码唯一 */
    @Select("select e.id,e.username,e.name,e.image as Image,d.name deptName from emp e left join dept d on e.dept_id = d.id " +
            "where e.username = #{username} and e.password = #{password}")
    Emp loginByUsernameAndPassword(Emp emp);

    /* 根据id以及用户名称查询用户 */
    @Select("select * from emp where password = #{oldPassword} and username = #{username}")
    Emp getEmpByIdPassword(updatePasswordParam passwordParam);

    /* 根据id以及用户名称更新密码 */
    @Update("update emp set password = #{newPassword} where id = #{id} and username = #{username}")
    int updatePassword(updatePasswordParam passwordParam);

}
