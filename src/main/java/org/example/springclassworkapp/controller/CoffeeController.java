package org.example.springclassworkapp.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.springclassworkapp.service.CoffeeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@Slf4j
@RestController
@RequestMapping("/api/v1")
public class CoffeeController {

    private final CoffeeService
            coffeeService;

    public CoffeeController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }

    @GetMapping("/coffees")
//    public List<Coffee>
//    getAllCoffees() {
//
//        return coffeeService
//                .getAllCoffees();
//    }

    public Map<String, Object> getCoffees() {
        Map<String, Object> res = new HashMap<>();
        res.put("Status code", HttpStatus.OK.value());
        res.put("Message", "Get Coffee successfully");
        res.put("coffees", coffeeService.getAllCoffees());
        log.info("Get Coffee successfully");

        return res;
    }

}