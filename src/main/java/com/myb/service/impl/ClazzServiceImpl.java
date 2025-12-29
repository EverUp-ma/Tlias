package com.myb.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.myb.mapper.clazzMapper;
import com.myb.pojo.ClassQueryParam;
import com.myb.pojo.Clazz;
import com.myb.pojo.PageResult;
import com.myb.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private clazzMapper clazzMapper;

    /* 分页查询班级 */
    @Override
    public PageResult<Clazz> pageSelectClass(ClassQueryParam classQueryParam){
        /* 设置查询 */
        PageHelper.startPage(classQueryParam.getPage(),classQueryParam.getPageSize());
        /* 开始查询 */
        List<Clazz> classList = clazzMapper.pageSelectClass(classQueryParam);
        /* 封装并返回查询结果 */
        Page<Clazz> p = (Page<Clazz>) classList;
        return new PageResult<Clazz>(p.getTotal(),p.getResult());
    }

    /* 添加新班级 */
    @Override
    public void addNewClazz(Clazz clazz){
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.addNewClazz(clazz);
    }

    /* 根据id删除班级 */
    @Override
    public void deleteClazzById(Integer id){
        clazzMapper.deleteById(id);
    }

    /* 根据id查询部门 -- 查询回显 */
    @Override
    public Clazz selectClazzById(Integer id){
        return clazzMapper.selectById(id);
    }

    /* 根据id修改部门 */
    @Override
    public void updateClazzById(Clazz clazz){
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateById(clazz);
    }

    /* 查询所有班级 */
    @Override
    public List<Clazz> selectAllClazz(){
        return clazzMapper.selectAllClazz();
    }

}
