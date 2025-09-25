package com.example.signozdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
@RestController
public class SignozDemoApplication {

    private static final Logger logger = LoggerFactory.getLogger(SignozDemoApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(SignozDemoApplication.class, args);
    }

    @GetMapping("/hello")
    public String hello() {
        logger.info("Hello from SigNoz Demo Application!");
        return "Hello, World!";
    }
}
