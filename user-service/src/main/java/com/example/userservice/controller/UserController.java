package com.example.userservice.controller;

import com.example.commonmodule.entity.Order;
import com.example.commonmodule.entity.User;
import com.example.userservice.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@RestController
@RequestMapping(value = "/user")
public class UserController {

    @Autowired
    private LoginService loginService;

    @Autowired
    private StreamBridge streamBridge;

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

    /**
     * @param order
     * @return
     * 测试: curl -X POST http://localhost:9083/user/event \
     *      -H "Content-Type: application/json" \
     *      -d '{"orderId":"123","productName":"Laptop"}'
     */
    @PostMapping(value = "/event",
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public String Event(@RequestBody Order order){
        System.out.println("Raw JSON: " + order.toString());
//        System.out.println("Received order:" + order.getOrderName());
        // 发送消息到 Kafka（bindingName 与配置文件中的 output 一致）
        boolean send = streamBridge.send("order-out-0", order);
        if (send) {
            return "User sent: " + order.getOrderId();
//            return "sucessful";
        }else {
            return "Failed to send order";
        }
    }
}
