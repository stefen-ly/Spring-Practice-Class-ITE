package org.example.springclassworkapp.config;

import org.example.springclassworkapp.entity.Car;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CarConfig {

    @Bean("car1")
    public Car car() {
        return new Car();
    }

}
