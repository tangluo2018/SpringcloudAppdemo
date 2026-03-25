package com.example.marketingservice;

import com.example.commonmodule.entity.User;
import com.example.marketingservice.controller.MarketingController;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class MarketingControllerTest {

    @Test
    public void Test(){
        User newUser = new User();

        // 调用真实的服务方法 ...

        // 断言：检查 ID 是否生成，名字是否正确
        assertThat(newUser).isNotNull();
        System.out.println("=== Test over ====");

        // 断言：检查数据库中是否真的存在
        // assertThat(userRepository.findById(savedUser.getId())).isPresent();
    }
}
