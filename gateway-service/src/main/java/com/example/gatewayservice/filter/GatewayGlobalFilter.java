package com.example.gatewayservice.filter;

import org.jspecify.annotations.NullMarked;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;

@Component
public class GatewayGlobalFilter implements GlobalFilter, Ordered {

    private final static String ACCESS_TOKEN = "Access-token";

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Value(value = "${app.gateway.white-list}")
    private List<String> white_list;        //Spring自动转为 List！

//    private static final List<String> white_list = Arrays.asList(
//            "/user/event",
//            "/user/test"
//    );

    @Override
    @NullMarked
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        System.out.println("执行全局过滤器...");
        var request  = exchange.getRequest();
        String uri = request.getURI().getPath();
        String token = request.getHeaders().getFirst(ACCESS_TOKEN);
        System.out.println(token);

        // 如果是白名单路径，直接放行
        if (white_list.stream().anyMatch(uri::startsWith)) {
            return chain.filter(exchange);
        }

        if(skipFilter(uri)){
            return chain.filter(exchange);
        }

        if (token == null || token.isEmpty()) {
            // 如果没有 token，直接返回 401  Unauthorized
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            // 结束响应，不再向下传递
            return exchange.getResponse().setComplete();
        }

        if(!redisTemplate.hasKey("test_user")){
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
            String errorMessage = "{\"error\": \"" + "用户未登入或登入超时" + "\"}";
            return exchange.getResponse()
                    .writeWith(Mono.just(exchange.getResponse().bufferFactory().wrap(errorMessage.getBytes())));
        }

        //验证通过，继续执行下一个过滤器或转发到微服务
        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return 0;
    }

    private boolean skipFilter(String uri){
        return uri.startsWith("/user/login");
    }
}
