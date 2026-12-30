package com.beeguard.controleservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients // Active OpenFeign pour les appels synchrones entre microservices
public class ControleServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ControleServiceApplication.class, args);
    }
}
