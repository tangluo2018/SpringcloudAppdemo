package com.example.orderservice.component;

import com.example.commonmodule.entity.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
public class OrderStream {

    private static final Logger log = LoggerFactory.getLogger(OrderStream.class);

    @Bean
    public Consumer<Order> orderConsumer() {
        System.out.println("Received order event");
        return order -> {
            System.out.println("Received order: " + order.getOrderName());
            // 处理订单业务逻辑，例如存入数据库等
            // processOrder(order);
        };
    }
}
