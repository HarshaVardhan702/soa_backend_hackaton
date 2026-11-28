package com.harsha.insurance.eureka;

@org.springframework.boot.autoconfigure.SpringBootApplication
@org.springframework.cloud.netflix.eureka.server.EnableEurekaServer
public class EurekaServerApplication {
    public static void main(String[] args) { org.springframework.boot.SpringApplication.run(EurekaServerApplication.class, args); }
}
