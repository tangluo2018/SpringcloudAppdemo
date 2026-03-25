package com.example.userservice.controller;

import com.example.userservice.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@RestController
@RequestMapping(value = "/user")
public class UserController {

    @Autowired
    private LoginService loginService;

    @GetMapping(value = "/test")
    public String test(){
        return "This is user service";
    }

    @PostMapping(value = "/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model){
        System.out.println("=== 用户登录 ===");
        System.out.println("接收到的用户名: " + username);
        System.out.println("接收到的密码: " + password);
        //String userId = "test";
        //验证账号
        //loginService.verify()

        //jwt生成token，并存到redis中，再将token返回给客户端
        String token = loginService.createToken(username);
        loginService.saveToken(username, token);

        return token;
    }
}
