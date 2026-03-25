package com.example.commonmodule.entity.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTCreator;
import com.auth0.jwt.algorithms.Algorithm;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtUtil {

    private final static String USERNAME = "admin";

    //这个KEY很重要,签名的核心,其实不能这么明文写在这里!
    private final static String KEY = "token_key";

    public final static int TOKEN_TIME_OUT = 60 * 60;

    public static String createToken(String userId){

        //生成Header.Payload.Signature格式的token
        JWTCreator.Builder jwtBuilder = JWT.create();
        Map<String, Object> headers = new HashMap<>();
        headers.put("typ", "jwt");
        headers.put("alg", "hs256");

        String token = jwtBuilder.withHeader(headers)
                .withClaim("userId", userId)
                .withExpiresAt(new Date(System.currentTimeMillis() + TOKEN_TIME_OUT))
                .withIssuedAt(new Date(System.currentTimeMillis()))
                .withIssuer(USERNAME)
                .sign(Algorithm.HMAC256(KEY));

        System.out.println(token);
        return token;
    }
}
