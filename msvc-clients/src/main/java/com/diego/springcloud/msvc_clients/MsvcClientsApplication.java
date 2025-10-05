package com.diego.springcloud.msvc_clients;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
public class MsvcClientsApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsvcClientsApplication.class, args);
    }
}
