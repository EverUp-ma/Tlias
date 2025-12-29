package com.myb.mapper;

import com.myb.pojo.Emp;
import com.myb.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import java.util.List;

/**
 * 操作员工基本信息
 * */

@Mapper
public interface EmpMapper {

    /*================================== 原始分页查询 ==================================*/

    /* 查询总记录数 */
    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
    Long getTotalRecords();

    /* 分页查询、按最后修改时间降序 */
    @Select("select e.* ,d.name deptName from emp e left join dept d on e.dept_id = d.id " +
            "order by e.update_time desc limit #{start},#{pageSize}")
    List<Emp> getEmpLimit(Integer start,Integer pageSize);

    /*================================== pageHelper分页查询 ==================================*/
    /**
    * 实现机制
    * 1、pageHelper通过将开发者传入的SQL语句改造为 " select count(0) from __  "类型查询表中的总记录数
    * 2、在开发者传入的SQL语句后字符串拼接 "limit ?,?" 实现分页查询
    * 注意事项
    * 1、使用pageHelper时SQL语句后不能添加分号避免字符串拼接错误
    * 2、pageHelper只会对紧跟在其后的第一条SQL语句进行分页处理，后面再次调用就直接查询所有记录
    **/
    List<Emp> getEmpLimitByPageHelper(EmpQueryParam empQueryParam);

    /*================================== 添加新员工 ——> 保存员工基本信息 ==================================*/
    @Options(useGeneratedKeys = true,keyProperty = "id")    // 获取插入表中后数据库自动生成的主键并赋值给emp类的id属性
    @Insert("insert into emp" +
    "(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
    "values" +
    "(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime});")
    void insertNewEmp(Emp emp);

    /*================================== 删除新员工 ——> 删除员工基本信息 ==================================*/
    void deleteByIds(List<Integer> ids);

    /*================================== 修改员工  ———> 查询回显 ==================================*/
    Emp selectEmpById(Integer id);

    /*================================== 修改员工  ———> 执行更新 ==================================*/
    void updateById(Emp emp);

    /*================================== 查询所有员工 ==================================*/
    @Select("select * from emp")
    List<Emp> selectAllEmp();
}
