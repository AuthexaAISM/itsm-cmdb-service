package com.itsm.cmdb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ItsmCmdbServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ItsmCmdbServiceApplication.class, args);
    }
}
