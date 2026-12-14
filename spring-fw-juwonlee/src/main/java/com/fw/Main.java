package com.fw;

import com.fw.week11.AppConfig;
import com.fw.week11.OrderService;
import com.fw.week11.SignupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@Slf4j
public class Main {

    public static void main(String[] args) {
        log.info("Hello World");

        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            SignupService signupService = context.getBean(SignupService.class);
            signupService.signup("홍길동", "20");
            signupService.signup(" ", "13");
            signupService.signup("홍길동", "abc");

            OrderService orderService = context.getBean(OrderService.class);
            orderService.order(" book-001 ", "2026/10/25");
            orderService.order(" ", "2026/10/25");
            orderService.order("book-001", "2026/02/30");
        }
    }
}
