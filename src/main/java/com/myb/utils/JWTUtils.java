package com.myb.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

/**
 * 该类负责生成JWT令牌以及解析JWT令牌
 **/

public class JWTUtils {

    private static final String secretKey = "5p+z6LSv5LiA";    // 编码密钥 -->  由'柳贯一' 经Base64编码获得
    private static  final Long exprTime = (long) (12 * 60 * 60 *1000);   // 令牌生效时间为12小时（毫秒级）

    /* 生成JWT令牌 */
    // 参数data为用户自定义的内容(格式为json编码)：例如{"id":1,"username":"柳贯一"}
    public static String buildToken(Map<String, Object> data){
        // 生成JWT令牌
        return Jwts.builder()
                .signWith(SignatureAlgorithm.HS256,secretKey)   // 定义编码算法以及密钥
                .addClaims(data)    // 添加用户自定义信息
                .setExpiration(new Date(System.currentTimeMillis() + exprTime))  // 设置令牌生效时间
                .compact();        // 生成令牌
    }


    /* 解析令牌 */
    public static Claims parseToken(String token) throws Exception {
        return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody();
    }
}
