package com.myb.mapper;


import com.myb.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 访问数据库并返回查询结果，最底层
 * */

@Mapper
public interface deptMapper {

    /* 查询所有部门信息*/
    @Select("select id,name,create_time,update_time from dept order by update_time desc;")
    List<Dept> SelectAllDept();

    /* 根据id查询部门 */
    /* #{} 为占位符，采用预编译的处理方法，避免出现SQL注入问题 */
    @Select("select id, name, create_time, update_time from dept where id = #{id}")
    Dept getDeptById(Integer id);

    /* 根据id修改部门 */
    @Update("update dept set name = #{name},update_time = #{updateTime} where id = #{id}")
    void updateDeptById(Dept dept);

    /* 添加新数据 */
    @Insert("insert into dept(name, create_time, update_time) value (#{name}, #{createTime}, #{updateTime})")
    void addNewDept(Dept dept);

    /* 根据id删除部门 */
    @Delete("delete from dept where id = #{id}")
    void deleteDeptByID(Integer id);

}
