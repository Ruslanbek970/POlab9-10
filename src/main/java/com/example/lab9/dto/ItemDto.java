package com.example.lab9.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemDto {
    private Long id;
    private String name;
    private Integer price;
    private Integer quantity;
    private Long  manufacturer;
}
