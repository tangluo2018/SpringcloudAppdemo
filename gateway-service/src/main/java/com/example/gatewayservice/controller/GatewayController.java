package com.example.gatewayservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/gateway")
public class GatewayController {

    @Value("${spring.cloud.gateway.server.webflux.routes[0].id}")
    private String configValue;

    @GetMapping("/getconfig")
    public String getConfigInfo(){
        System.out.println("当前生效的配置是: " + configValue);
        return configValue;
    }
}
