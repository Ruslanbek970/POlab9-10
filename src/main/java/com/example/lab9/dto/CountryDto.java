package com.example.lab9.dto;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryDto {
    private Long id;
    private String name;
    private String code;
}
