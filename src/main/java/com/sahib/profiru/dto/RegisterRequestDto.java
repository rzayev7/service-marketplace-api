package com.sahib.profiru.dto;

import com.sahib.profiru.entity.Role;
import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class RegisterRequestDto {
    private String name;
    private String email;
    private String password;
    private Role role;
}
