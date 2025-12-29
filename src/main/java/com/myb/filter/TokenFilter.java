package com.myb.filter;

import com.myb.utils.CurrentHolder;
import com.myb.utils.JWTUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import java.io.IOException;

/**
 * 过滤器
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

@WebFilter(urlPatterns = "/*")   // 要拦截的访问链接
@Slf4j
public class TokenFilter implements Filter {

    /* 初始化拦截器，只在Web服务器启动时调用一次、用于环境准备和资源准备 */
    @Override
    public void init(FilterConfig filterConfig){
        log.info("Web服务器启动，拦截器Filter初始化!");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain)
    throws IOException, ServletException{
        // 1、将参数由servlet转化为Http
        HttpServletRequest request = (HttpServletRequest) servletRequest;  // 请求
        HttpServletResponse response = (HttpServletResponse) servletResponse;  //响应
        // 2、获取请求URL或URI
            //URL与URI区别(http://localhost:8080/Emp/login)
            // URI：资源访问路径：/Emp/login
            // URL：整个访问路径：http://localhost:8080/Emp/login
        String requestURI = request.getRequestURI();
        log.info("拦截的资源访问路径：{}",requestURI);
        // 3、判断请求中是否调用login接口进行登录操作
        if(requestURI.contains("/login")){
            log.info("该请求为登录操作，放行");
            chain.doFilter(request,response);
            return;
        }
        // 4、获取请求头中的Token
        String token = request.getHeader("token");
        // 5、判断Token是否存在，如果不存在响应401
        if (token == null || token.isEmpty()){
            log.info("令牌为空，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        // 6、解析Token，解析失败响应401
        try{
            Claims claims = JWTUtils.parseToken(token);
            /* 向线程的局部变量内写入当前登录的用户id */
            CurrentHolder.setCurrentId(Integer.valueOf(claims.get("id").toString()));
        }catch (Exception e){
            log.info("令牌非法，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        // 7、放行
        chain.doFilter(request,response);
        // 释放线程的局部变量内存
        CurrentHolder.remove();
    }


    /* 销毁拦截器，同样只在Web服务器关闭时运行一次，用于环境清除以及资源释放 */
    @Override
    public void destroy() {
        log.info("Web服务器关闭，拦截器Filter被销毁!");
    }
}
