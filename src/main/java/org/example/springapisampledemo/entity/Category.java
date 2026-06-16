package org.example.springapisampledemo.entity;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Category {
    private Integer id;
    private String name;
    private String description;
    private Boolean isActive;
}
