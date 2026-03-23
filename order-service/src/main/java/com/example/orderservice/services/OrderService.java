package com.example.orderservice.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Service;

@Service
/*动态刷新nacos中的配置config*/
@RefreshScope
public class OrderService {

    @Value("${config.info}")
    private String configInfo;

    public String getConfigInfo(){
        return configInfo;
    }
}
