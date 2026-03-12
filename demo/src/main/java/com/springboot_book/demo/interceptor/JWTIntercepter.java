package com.springboot_book.demo.interceptor;

import com.alibaba.fastjson2.JSONObject;
import com.springboot_book.demo.domain.Code;
import com.springboot_book.demo.domain.Result;
import com.springboot_book.demo.util.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;

public class JWTIntercepter implements HandlerInterceptor {
    public static final Logger LOGGER = LoggerFactory.getLogger(JWTIntercepter.class);

    /**
     * 添加用户身份认证
     * @param request
     * @param response
     * @param handler
     * @return
     * @throws Exception
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

            if(request.getMethod().toUpperCase().equals("OPTIONS")){
      return true;
    }

        String jwttoken =  request.getHeader("token");
        //设置响应头（告知浏览器：响应的数据类型为json、响应的数据编码表为utf-8）
        response.setContentType("application/json;charset=utf-8");
        if (jwttoken == null || jwttoken.isEmpty()) {
//            System.out.println("jwttoken为空");
            response.getWriter().write(sendtokenEror("空token"));
            return false;
        }
        try {
//            System.out.println(jwttoken);
            Claims claims = JwtUtil.parseJWT(jwttoken);
//            System.out.println(claims);
            if (claims.getExpiration().before(new Date())){
//                System.out.println("token过期");
                response.getWriter().write(sendtokenEror("token过期"));
                return false;
            }
        } catch (JwtException e) {
//            System.out.println("token错误");
            response.getWriter().write(sendtokenEror("token错误"));
//            LOGGER.info("JWT解析异常:" + e.getMessage());
            return false;
        }
//        System.out.println("JWT解析成功");
        return true;
    }

    public String sendtokenEror(String message){
        Result responseResult = new Result(Code.TOKEN_ERROR, "",message);
        //把Result对象转换为JSON格式字符串 (fastjson是阿里巴巴提供的用于实现对象和json的转换工具类)
        String json = JSONObject.toJSONString(responseResult);
        return json;
    }

}