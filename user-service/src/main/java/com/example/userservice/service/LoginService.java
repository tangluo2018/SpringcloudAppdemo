package com.example.userservice.service;

import com.example.commonmodule.entity.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class LoginService {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    public String verify(){
        return null;
    }

    public String createToken(String userId){
        return JwtUtil.createToken(userId);
    }

    public void saveToken(String userId, String token){
        redisTemplate.opsForValue().set(userId, token, JwtUtil.TOKEN_TIME_OUT, TimeUnit.SECONDS);
    }
}
