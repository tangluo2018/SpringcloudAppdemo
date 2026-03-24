package com.example.marketingservice.controller;

import com.example.commonmodule.entity.Order;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/marketing")
public class MarketingController {

    @GetMapping("/test")
    public String test(){
        return "This is marketing service.";
    }

    @PostMapping("/coupon")
    public String useCoupon(@RequestBody Order order){
        return order.getOrderName() + " "+ "use coupon successfully 222";
    }
}
