package com.sahib.profiru.controller;

import com.sahib.profiru.dto.LoginRequestDto;
import com.sahib.profiru.dto.RegisterRequestDto;
import com.sahib.profiru.service.JwtService;
import com.sahib.profiru.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    UserService userService;
    @Autowired
    public AuthController (UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/register")
    public String registerUser(@RequestBody RegisterRequestDto requestDto){
        userService.registerUser(requestDto);
        return "User registered successfully";
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody LoginRequestDto requestDto){
        return userService.loginUser(requestDto);
    }

}
