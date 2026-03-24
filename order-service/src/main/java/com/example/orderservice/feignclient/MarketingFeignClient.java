package com.example.orderservice.feignclient;

import com.example.commonmodule.entity.Order;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient(value = "marketing-service")
public interface MarketingFeignClient {

    @PostMapping(value = "/marketing/coupon")
    String useCoupon(@RequestBody Order order);
}
