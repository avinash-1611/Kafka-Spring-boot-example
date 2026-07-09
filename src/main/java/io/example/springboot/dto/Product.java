package io.example.springboot.dto;

import lombok.Data;

@Data
public class Product {

    private int id;
    private String productName;
    private double price;

    // Getter for all fields @Getter
    // setter for all non final fields @Setter
    // toString() ToString()
    // equals()  EqualsAndHashCode
    // hashcode()
    // constructor for required fields RequiredArgsConstructor

}
