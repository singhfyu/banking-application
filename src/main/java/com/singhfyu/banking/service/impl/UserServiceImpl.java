package com.singhfyu.banking.service.impl;

import com.singhfyu.banking.Security.JWTUtil;
import com.singhfyu.banking.entity.User;
import com.singhfyu.banking.exception.InvalidCredentialsException;
import com.singhfyu.banking.repository.UserRepository;
import com.singhfyu.banking.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final JWTUtil jwtUtil;

    @Override
    public void register(User user) {
       user.setPassword(passwordEncoder.encode(user.getPassword()));
       if(userRepository.findByUsername(user.getUsername()).isPresent()){
           throw new IllegalArgumentException("Username already exists !");
       }
       userRepository.save(user);
    }

    @Override
    public String login(String username, String password) {
        User user = userRepository.findByUsername(username).orElseThrow(()-> new InvalidCredentialsException("Invalid username or password !"));
        if(!passwordEncoder.matches(password,user.getPassword())){
            throw new InvalidCredentialsException("Invalid username or password !");
        }
        return jwtUtil.generateToken(username);
    }
}
