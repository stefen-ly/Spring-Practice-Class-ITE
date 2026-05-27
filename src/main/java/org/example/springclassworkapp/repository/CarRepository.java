package org.example.springclassworkapp.repository;

import org.example.springclassworkapp.entity.Car;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CarRepository {
    private final static ArrayList<Car> cars = new ArrayList<Car>(){{
        add(new Car());
        add(new Car());
        add(new Car());
    }};

    public List<Car> getAllCars(){
        return cars;
    }
}
