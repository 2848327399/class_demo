package com.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ApplicationContextExample {

    public static void main(String[] args) {

        // 创建 Spring 容器 = 中介者
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example");

        // 从容器中获取 Service
        Service service = context.getBean(Service.class);
        service.serve();

        context.close();
    }
}
