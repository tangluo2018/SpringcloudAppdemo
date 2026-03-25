package com.example.orderservice.controller;

import com.example.commonmodule.entity.Order;
import com.example.orderservice.feignclient.MarketingFeignClient;
import com.example.orderservice.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private MarketingFeignClient marketingFeignClient;

    @GetMapping(value = "test")
    public String test() {
        return "This is an order service.";
    }

    @RequestMapping(value = "/echo/{string}", method = RequestMethod.GET)
    public String echo(@PathVariable String string) {
        return "Hello Nacos Discovery " + string;
    }

    @GetMapping(value = "/getconfiginfo")
    private String getConfigInfo(){
        return orderService.getConfigInfo();
    }

    @PostMapping(value = "/create")
    private String createOder(){
        Order order = new Order();
        order.setOrderId("order001");
        order.setOrderName("一个名牌包包");
        orderService.orderCreate(order);
        //创建订单的时候调佣优惠券服务
        return marketingFeignClient.useCoupon(order);
    }

    @PostMapping(value = "/createtest")
    private ResponseEntity<String> createOderTest(){
        Order order = new Order();
        order.setOrderId("order_test");
        order.setOrderName("order_test");
        orderService.orderCreate(order);
        return ResponseEntity.ok("{ordername: order_test}");
    }

}
