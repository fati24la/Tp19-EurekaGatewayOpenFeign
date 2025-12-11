package com.tp.tp19eurekaserver;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class Tp19EurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp19EurekaServerApplication.class, args);
    }

}
