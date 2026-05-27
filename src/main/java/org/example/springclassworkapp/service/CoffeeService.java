package org.example.springclassworkapp.service;

import org.example.springclassworkapp.entity.Coffee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CoffeeService {
    List<Coffee> getAllCoffees();
}