package com.myb.controller;


import com.myb.pojo.Emp;
import com.myb.pojo.LoginInfo;
import com.myb.pojo.Result;
import com.myb.pojo.updatePasswordParam;
import com.myb.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private LoginService loginService;

    /* 登录 */
    @PostMapping
    public Result login(@RequestBody Emp emp){
        LoginInfo info = loginService.login(emp);
        if (info != null){
            return Result.success(info);
        }
        return Result.error("用户名称或密码错误");
    }

    /* 修改密码 */
    @PostMapping("/updatePsd")
    public Result updatePassword(@RequestBody updatePasswordParam passwordParam){
        boolean result = loginService.updatePassword(passwordParam);
        if(result){
            return Result.success();
        }
        return Result.error("用户名或密码错误，请重试");
    }

}
