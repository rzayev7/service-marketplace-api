package com.sahib.profiru.service;

import com.sahib.profiru.dto.LoginRequestDto;
import com.sahib.profiru.dto.RegisterRequestDto;
import com.sahib.profiru.entity.User;
import com.sahib.profiru.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    UserRepository userRepository;
    PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public User registerUser(RegisterRequestDto requestDto){
        if(userRepository.findByEmail(requestDto.getEmail()) != null){
            throw new RuntimeException("Email already exists");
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
            throw new RuntimeException("User not found");
        }

        if(passwordEncoder.matches(loginRequestDto.getPassword(),user.getPassword())){
            return "success";
        }
        throw new RuntimeException("password is incorrect");
    }

}
