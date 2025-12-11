package com.example.lap9.service;

import com.example.lap9.dto.LoginRequestDTO;
import com.example.lap9.dto.LoginResponseDTO;
import com.example.lap9.dto.RegisterRequestDTO;
import com.example.lap9.dto.UserResponseDTO;

public interface UserService {
    
    LoginResponseDTO login(LoginRequestDTO loginRequest);
    
    UserResponseDTO register(RegisterRequestDTO registerRequest);
    
    UserResponseDTO getCurrentUser(String username);
}
