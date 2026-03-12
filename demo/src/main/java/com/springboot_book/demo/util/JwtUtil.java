package com.springboot_book.demo.util;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.springboot_book.demo.domain.User;
import io.jsonwebtoken.*;
import org.springframework.util.StringUtils;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.Date;
import java.util.UUID;

/**
 * JWT工具类
 */
public class JwtUtil {

    // 令牌秘钥
    private static final String secret = "secret";

    // 令牌有效期（默认60分钟）
    private static final Long expiration = 60 * 60L * 1000;

    /**
     * 随机码
     */
    public static String getUUID(){
        return UUID.randomUUID().toString().replaceAll("-","");
    }


    /**
     * 根据用户信息生成token
     */
     public static String generateToken(User user) {
         return getJwtBuilder(user);
     }

    /**
     * 生成token
     * @param
     * @return
     */
    private static String getJwtBuilder(User user) {
        SecretKey secretKey = generalKey();
        return Jwts.builder()									//这里其实就是new一个JwtBuilder，设置jwt的body
                //header
                .setHeaderParam("type","JWT")
                .setHeaderParam("alg","HS256")
                //payload  装载数据的部分
                .claim("username",user.getUsername())
//                .claim("role",user.getrole())
                .setSubject(user.getUsername())					//sub(Subject)：代表这个JWT的主体，即它的所有人，是一个json字符串
                .setId(getUUID())								//设置jti(JWT ID)：是JWT的唯一标识，根据业务需要
                .signWith(SignatureAlgorithm.HS256, secretKey)	//设置签名使用的签名算法和签名使用的秘钥
                .setExpiration(getExpirationDate())				//设置过期时间
                .compressWith(CompressionCodecs.GZIP)			//用于在创建 JWT 时启用 Gzip 压缩。这可以帮助减小 JWT 字符串的大小，从而在传输过程中减少网络开销。
                .compact();
    }

    /**
     * 生成token的过期时间
     * @return
     */
    private static Date getExpirationDate(){
        return new Date(System.currentTimeMillis() + expiration);
    }

    /**
     * 解析
     * @param token
     * @return
     * @throws Exception
     */
    public static Claims parseJWT(String token) throws Exception {
        try {
            SecretKey secretKey = generalKey();
            Claims claims = Jwts.parser()
                    .setSigningKey(secretKey)
                    //.build()
                    .parseClaimsJws(token)
                    .getBody();
            return claims;
        } catch (ExpiredJwtException e) {
            return e.getClaims();
        }

    }

    /**
     * 生成加密后的秘钥 secretKey
     *
     * @return
     */
    public static SecretKey generalKey() {
        byte[] encodedKey = Base64.getDecoder().decode(secret);
        SecretKey key = new SecretKeySpec(encodedKey, 0, encodedKey.length, "AES");
        return key;
    }

    /**
     * 获取当前token的用户信息
     * @param token
     * @return
     */
    public String getUsernameFromToken(String token){
        String username;
        try {
            Claims claims = parseJWT(token);
            username = claims.getSubject();
        }catch (Exception e){
            username = "";
        }
        return username;
    }


    /**
     * 刷新token
     */
    public String refreshToken(String token) throws Exception {
        SecretKey secretKey = generalKey();
        String subject = Jwts
                .parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody().getSubject();

        // 验证用户信息
        User user = JSONObject.parseObject(subject,User.class);
        if (StringUtils.isEmpty(user)){
            return "";
        }
//        return getJwtBuilder(JSON.toJSONString(user));

        return getJwtBuilder(user);
    }


}
