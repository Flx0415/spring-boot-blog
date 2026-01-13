package com.demo.mycloud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MycloudApplication {

    public static void main(String[] args) {
        System.out.println("............系统启动开始............");
        SpringApplication.run(MycloudApplication.class, args);
        System.out.println("............系统启动完成............");
    }

}
