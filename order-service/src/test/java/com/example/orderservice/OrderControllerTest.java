package com.example.orderservice;

import com.example.commonmodule.entity.Order;
import com.example.orderservice.controller.OrderController;
import com.example.orderservice.feignclient.MarketingFeignClient;
import com.example.orderservice.services.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

    @Autowired
    MockMvc mockMvc;

    // 2. 将真实的 UserService 替换为 Mock 对象
    @MockitoBean
    private OrderService orderService;

    @MockitoBean
    private MarketingFeignClient marketingFeignClient;

    @Test
    public void testCreateOder() throws Exception {
        // 定义 Mock 行为：当调用 getUser(1L) 时，返回一个假用户
//        when(orderService.orderCreate(new Order())).thenReturn("......");

        // 发起 HTTP Post 请求
        mockMvc.perform(post("/order/createtest"))
                .andExpect(status().isOk()) // 期望状态码 200
                .andExpect(jsonPath("$.ordername").value("order_test")); // 期望返回 JSON 中 name 为 "张三"

        // 验证 Mock 方法是否被调用过
//        verify(orderService, times(1)).orderCreate(new Order());
    }
}
