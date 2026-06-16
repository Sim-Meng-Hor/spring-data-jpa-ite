package org.example.springapisampledemo.entity;

import lombok.*;
import org.example.springapisampledemo.dto.ProductRequest;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Product {
    private int id;
    private String name;
    private  String description;
    private float price;
    private int userId; // user who create product


}
