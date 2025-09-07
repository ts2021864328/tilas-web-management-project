package com.itheima.interceptor;

import com.itheima.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 方法2：使用SpringMVC提供的拦截器功能,拦截前端发来的请求
 *
 * Filter vs Interceptor:
 * Filter拦截范围更大，可以拦截所有资源，
 * 而Interceptor拦截范围更小，只能拦截spring环境中的资源，如：Spring框架下的这个项目的所有资源。
 */
@Slf4j
@Component // 添加到Spring容器中, 可以用于autowired自动注入到WebConfig中使用
public class TokenInterceptor implements HandlerInterceptor {

    /**
     * 前置处理，目标方法运行之前拦截请求
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

//        // 1. 获取请求路径
//        String requestURI = request.getRequestURI(); //  /login
//
//        // 2. 判断是否是登录请求，如果请求路径包含/login，则是登录请求，就放行.
//        if(requestURI.contains("/login")){
//            log.info("登录请求，放行");
//            return true; // true 放行, false 拦截
//        }

        // 如果WebConfig在添加拦截器时说明了.excludePathPatterns("/login"); 那么就不需要↑↑↑这些逻辑代码

        // 3. 获取请求头token
        String token = request.getHeader("token");

        // 4. 判断token是否存在，如果不存在，说明用户还没登录，返回错误信息（响应401状态码）
        if(token == null || token.isEmpty()){
            log.info("令牌为空，响应401");
            response.setStatus(401);
            return false;
        }

        // 5. 如果token存在，校验token，如果校验失败，返回错误信息（响应401状态码）
        try {
            JwtUtils.parseToken(token); //校验token是否正确（是否被篡改过，等等。。）
        } catch (Exception e) {
            log.info("令牌非法，响应401");
            response.setStatus(401);
            return false;
        }
        // 6. 如果token存在，校验成功，则放行
        log.info("令牌合法，放行");
        return true;
    }
}
