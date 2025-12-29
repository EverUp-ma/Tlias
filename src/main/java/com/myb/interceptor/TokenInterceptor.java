package com.myb.interceptor;

import com.myb.utils.JWTUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
/**
 * 拦截器
 * 该类的主要作用为拦截访问所有请求并获取登录令牌，如果令牌不存在、为空、解析出错则直接返回状态码401未认证(SC_UNAUTHORIZED)
 * 表明此次访问没有进行认证，需要进行登录
 * 如果令牌认证成功则直接放行，调用系统其他接口并放回请求数据
 * 主要流程如下(doFilter)：
 * 1、获取请求URL或URI
 * 2、判断请求中是否调用login接口进行登录操作，由于登录接口无需令牌认证
 *   所有直接放行(否则会出现左右脑互驳现象：访问登录接口需要认证令牌，令牌只有在登录后才能根据登录信息生成)
 * 3、获取请求头中的Token
 * 4、判断Token是否存在，如果不存在响应401
 * 5、解析Token，解析失败响应401
 * 6、放行
 **/

//@Component
@Slf4j
public class TokenInterceptor implements HandlerInterceptor {

    /* 在访问目标资源之前执行，放行--返回true，不放行--返回false */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
    throws Exception {

        // 1、获取请求URL或URI
        //URL与URI区别(http://localhost:8080/Emp/login)
        // URI：资源访问路径：/Emp/login
        // URL：整个访问路径：http://localhost:8080/Emp/login
        String requestURI = request.getRequestURI();
        log.info("拦截的资源访问路径：{}",requestURI);
        // 2、判断请求中是否调用login接口进行登录操作
        if(requestURI.contains("/login")){
            log.info("该请求为登录操作，放行");
            return true;
        }
        // 3、获取请求头中的Token
        String token = request.getHeader("token");
        // 4、判断Token是否存在，如果不存在响应401
        if (token == null || token.isEmpty()){
            log.info("令牌为空，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        // 5、解析Token，解析失败响应401
        try{
            JWTUtils.parseToken(token);
        }catch (Exception e){
            log.info("令牌非法，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        // 5、放行
        log.info("令牌校验成功，放行");
        return true;
    }


    /* 访问完目标资源后执行 */
    //@Override
    //public void postHandle();


    /* 视图渲染完后执行，最后执行 */
    //@Override
    //public void afterCompletion();
}
