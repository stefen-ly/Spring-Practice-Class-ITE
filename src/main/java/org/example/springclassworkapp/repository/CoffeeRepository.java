package org.example.springclassworkapp.repository;

import org.example.springclassworkapp.entity.Coffee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CoffeeRepository {

    private final List<Coffee> coffees =
            new ArrayList<>();

    public CoffeeRepository(
            Coffee coffee1,
            Coffee coffee2,
            Coffee coffee3
    ) {
        coffees.add(coffee1);
        coffees.add(coffee2);
        coffees.add(coffee3);
        coffees.add(
                new Coffee(
                        "C004",
                        "Mocha",
                        6.50,
                        true
                )
        );

    }

    public List<Coffee> getCoffees() {
        return coffees;
    }
}