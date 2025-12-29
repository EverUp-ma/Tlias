package com.myb.mapper;

import com.myb.pojo.ClassQueryParam;
import com.myb.pojo.Clazz;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface clazzMapper {

    /* 分页查询班级 */
    List<Clazz> pageSelectClass(ClassQueryParam classQueryParam);

    /* 添加新班级 */
    @Insert("insert into clazz(name, room, begin_date, end_date, master_id, subject, create_time, update_time) " +
            "value (#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},#{createTime},#{updateTime})")
    void addNewClazz(Clazz clazz);

    /* 根据id删除班级 */
    @Delete("delete from clazz where id = #{id}")
    void deleteById(Integer id);

    /* 根据id查询班级 -- 查询回显 */
    @Select("select * from clazz where id = #{id}")
    Clazz selectById(Integer id);

    /* 根据id修改班级 */
    void updateById(Clazz clazz);

    /* 查询所有班级 */
    @Select("select * from clazz")
    List<Clazz> selectAllClazz();

}
