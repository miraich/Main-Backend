package com.andrey.mainbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class MainBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(MainBackendApplication.class, args);
    }
}
