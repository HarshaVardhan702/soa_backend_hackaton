package com.harsha.insurance.gateway;

@org.springframework.boot.autoconfigure.SpringBootApplication
@org.springframework.cloud.client.discovery.EnableDiscoveryClient
public class ApiGatewayApplication {
    public static void main(String[] args) { org.springframework.boot.SpringApplication.run(ApiGatewayApplication.class, args); }
}
