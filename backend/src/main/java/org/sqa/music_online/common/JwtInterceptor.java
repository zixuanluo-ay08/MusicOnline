package org.sqa.music_online.common;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.sqa.music_online.util.JwtUtil;

@Component
@Order(1)
public class JwtInterceptor implements HandlerInterceptor {

    /**
     * 校验jwt
     *
     * @param request
     * @param response
     * @param handler
     * @return
     */
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        System.out.println(request.getMethod().toUpperCase());
        if(request.getMethod().toUpperCase().equals("GET")){
            return true; // 通过所有OPTION请求
        }
        //判断当前拦截到的是Controller的方法还是其他资源
        if (!(handler instanceof HandlerMethod)) {
            //当前拦截到的不是动态方法，直接放行
            return true;
        }

        if ("/error".equals(request.getRequestURI())) {
            return true;
        }


        //1、从请求头中获取令牌
        String token = request.getHeader("Authorization").substring(7);

        //2、校验令牌
        try {
            Jws<Claims> claimsJws = JwtUtil.parseJWT(token);
            Long userId = Long.valueOf(claimsJws.getPayload().get("userId").toString());
            Integer isAdmin = Integer.valueOf(claimsJws.getPayload().get("isAdmin").toString());
            BaseContext.setIsAdminThreadLocal(isAdmin);
            BaseContext.setUserIdThreadLocal(userId);
            //3、通过，放行
            return true;
        } catch (Exception ex) {
            //4、不通过，响应401状态码
            response.setStatus(401);
            return false;
        }
    }
}
