package org.example.springclassworkapp.config;

import org.example.springclassworkapp.entity.Coffee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

@Configuration
public class CoffeeConfig {

    @Bean
    public Coffee coffee1() {
        return new Coffee(
                "C001",
                "Latte",
                4.50,
                true
        );
    }

    @Bean
    public Coffee coffee2() {
        return new Coffee(
                "C002",
                "Cappuccino",
                5.00,
                true
        );
    }

    @Bean
    public Coffee coffee3() {
        return new Coffee(
                "C003",
                "Americano",
                3.75,
                false
        );
    }

    @Bean
    public ArrayList<Coffee> coffeeList() {

        ArrayList<Coffee> coffees = new ArrayList<>();

        coffees.add(coffee1());
        coffees.add(coffee2());
        coffees.add(coffee3());

        return coffees;
    }
}