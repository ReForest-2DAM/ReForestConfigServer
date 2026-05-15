package com.svalero.reforestconfigserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@EnableConfigServer
@SpringBootApplication
public class ReForestConfigServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReForestConfigServerApplication.class, args);
    }
}
