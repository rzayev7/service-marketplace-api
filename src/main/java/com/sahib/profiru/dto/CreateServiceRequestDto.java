package com.sahib.profiru.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateServiceRequestDto {
    private String title;
    private String description;
    private Double budget;
}
