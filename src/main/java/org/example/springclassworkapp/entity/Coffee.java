package org.example.springclassworkapp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Coffee {

    private String code;
    private String name;
    private Double price;
    private Boolean isAvailable;
}