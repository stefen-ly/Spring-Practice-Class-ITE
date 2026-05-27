package org.example.springclassworkapp.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.springclassworkapp.repository.CarRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/istad/api/v1")
public class CarController {

    private final CarRepository carRepository;

    public CarController(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @GetMapping("/list")
    public Map<String, Object> listCars(){
        Map<String, Object> res = new HashMap<>();
        res.put("Status: ", HttpStatus.OK.value());
        res.put("Message", "Get Cars successfully");
        res.put("Cars: ", carRepository.getAllCars());
        log.info("Get Cars successfully");

        return res;
    }
}
