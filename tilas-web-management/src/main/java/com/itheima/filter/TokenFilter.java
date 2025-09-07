package com.itheima.filter;

import com.itheima.utils.CurrentHolder;
import com.itheima.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

/**
 * 方法1: 使用由JavaWeb提供的Filter接口，实现拦截前端请求功能
 *
 * Filter vs Interceptor:
 * Filter拦截范围更大，可以拦截所有资源，
 * 而Interceptor拦截范围更小，只能拦截spring环境中的资源，如：Spring框架下的这个项目的所有资源。
 */
@Slf4j
@WebFilter(urlPatterns = "/*") //拦截前端发来的所有请求，除非有特定放行的请求，如：登录请求。这样可以拦截未登录的用户访问/deps, /emp...请求
public class TokenFilter implements Filter {

    /**
     * 看情况拦截请求
     */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse  response = (HttpServletResponse) servletResponse;

        // 1. 获取请求路径
        String requestURI = request.getRequestURI(); //  /login

        // 2. 判断是否是登录请求，如果请求路径包含/login，则是登录请求，就放行.
        if(requestURI.contains("/login")){
            log.info("登录请求，放行");
            filterChain.doFilter(request, response);
            return; // 结束执行
        }
        // 3. 获取请求头token
        String token = request.getHeader("token");

        // 4. 判断token是否存在，如果不存在，说明用户还没登录，返回错误信息（响应401状态码）
        if(token == null || token.isEmpty()){
            log.info("令牌为空，响应401");
            response.setStatus(401);
            return; // 结束执行
        }

        // 5. 如果token存在，校验token，如果校验失败，返回错误信息（响应401状态码）
        try {
            Claims claims = JwtUtils.parseToken(token);//校验token是否正确（是否被篡改过，等等。。）,并获取校验token的结果
            Integer empId = Integer.valueOf(claims.get("id").toString());//拿到校验token后的结果里的id,并转成Integer类型以便使用

            CurrentHolder.setCurrentId(empId); // 用CurrentHolder工具类将当前登录线程的员工id存储进ThreadLocal中
            log.info("当前登录员工id为：{}, 将其存入ThreadLocal", empId);

        } catch (Exception e) {
            log.info("令牌非法，响应401");
            response.setStatus(401);
            return; // 结束执行
        }
        // 6. 如果token存在，校验成功，则放行
        log.info("令牌合法，放行");
        filterChain.doFilter(request, response);

        // 7. 删除ThreadLocal中的数据(释放线程资源)
        CurrentHolder.remove();
    }
}
