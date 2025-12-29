package com.myb.service.impl;

import com.myb.mapper.loginMapper;
import com.myb.pojo.Emp;
import com.myb.pojo.LoginInfo;
import com.myb.pojo.updatePasswordParam;
import com.myb.service.LoginService;
import com.myb.utils.JWTUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;


@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private loginMapper loginMapper;


    /* 登录 */
    public LoginInfo login(Emp emp){
        // 1、调用mapper接口执行查询
        Emp e = loginMapper.loginByUsernameAndPassword(emp);
        // 2、组装查询结果
        /* 如果查询到结果，则将查询到的唯一用户中的id、username、name组装为标准的登录返回结果 */
        if (e != null){
            // 为登录的用户生成唯一的Token -- JWT令牌
            Map<String,Object> data = new HashMap<>();
            data.put("id",e.getId());
            data.put("username",e.getUsername());
            String Token = JWTUtils.buildToken(data);

            // 组装并返回结果
            return new LoginInfo(e.getId(),e.getUsername(),e.getName(),e.getImage(),e.getDeptName(),Token);
        }
        // 如果没有查询到登录用户则直接返回null -- 表明该用户不存在，无法进行登录操作
        return null;
    }

    /* 修改密码 */
    @Override
    public boolean updatePassword(updatePasswordParam passwordParam){
        Emp emp = loginMapper.getEmpByIdPassword(passwordParam);

        /* 检查用户是否存在 */
        if(emp == null){
            return false;
        }

        /* 否则执行更新操作 */
        int rows = loginMapper.updatePassword(passwordParam);
        return rows > 0;
    }
}
