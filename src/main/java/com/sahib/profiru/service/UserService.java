package com.sahib.profiru.service;

import com.sahib.profiru.dto.LoginRequestDto;
import com.sahib.profiru.dto.RegisterRequestDto;
import com.sahib.profiru.entity.User;
import com.sahib.profiru.exception.ConflictException;
import com.sahib.profiru.exception.ResourceNotFoundException;
import com.sahib.profiru.exception.UnauthorizedException;
import com.sahib.profiru.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    UserRepository userRepository;
    PasswordEncoder passwordEncoder;
    JwtService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder,  JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }
    public User registerUser(RegisterRequestDto requestDto){
        if(userRepository.findByEmail(requestDto.getEmail()) != null){
            throw new ConflictException("Email already exists");
        }
        User user = new User(
                requestDto.getName(),
                requestDto.getEmail(),
                passwordEncoder.encode(requestDto.getPassword()),
                requestDto.getRole()
        );

        return userRepository.save(user);
    }
    public String loginUser(LoginRequestDto loginRequestDto){
        User user = userRepository.findByEmail(loginRequestDto.getEmail());
        if(user==null){
            throw new ResourceNotFoundException("User not found");
        }
        if(!passwordEncoder.matches(loginRequestDto.getPassword(),user.getPassword())){
            throw new UnauthorizedException("Password is incorrect");
        }
        return jwtService.generateToken(loginRequestDto.getEmail());
    }
}
