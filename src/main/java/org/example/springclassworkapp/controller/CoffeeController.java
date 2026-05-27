package org.example.springclassworkapp.controller;

import org.example.springclassworkapp.entity.Coffee;
import org.example.springclassworkapp.service.CoffeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/v1")
public class CoffeeController {

    private final CoffeeService
            coffeeService;

    public CoffeeController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }

    @GetMapping("/coffees")
    public List<Coffee>
    getAllCoffees() {

        return coffeeService
                .getAllCoffees();
    }

}