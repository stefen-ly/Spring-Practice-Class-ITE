package org.example.springclassworkapp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Car {
    private String uuid;
    private String brand;
    private String model;
    private String color;
    private Double price;
    private Integer year;
    private Boolean isAvailable;
}
