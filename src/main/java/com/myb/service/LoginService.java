package com.myb.service;

import com.myb.pojo.Emp;
import com.myb.pojo.LoginInfo;
import com.myb.pojo.updatePasswordParam;

public interface LoginService {
    /* 登录 */
    LoginInfo login(Emp emp);

    /* 修改密码 */
    boolean updatePassword(updatePasswordParam passwordParam);

}
