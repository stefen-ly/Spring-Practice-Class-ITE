package org.example.springclassworkapp.service.serviceImpl;

import org.example.springclassworkapp.entity.Coffee;
import org.example.springclassworkapp.repository.CoffeeRepository;
import org.example.springclassworkapp.service.CoffeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoffeeServiceImpl implements CoffeeService {

    private final CoffeeRepository
            coffeeRepository;

    public CoffeeServiceImpl(
            CoffeeRepository coffeeRepository
    ) {
        this.coffeeRepository =
                coffeeRepository;
    }

    @Override
    public List<Coffee> getAllCoffees() {
        return coffeeRepository
                .getCoffees();
    }
}