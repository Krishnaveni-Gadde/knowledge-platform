package com.knowledgeplatform.auth.controller;

import com.knowledgeplatform.auth.dto.LoginRequest;
import com.knowledgeplatform.auth.dto.LoginResponse;
import com.knowledgeplatform.auth.dto.RegisterRequest;
import com.knowledgeplatform.auth.dto.RegisterResponse;
import com.knowledgeplatform.auth.service.AuthService;
import com.knowledgeplatform.auth.service.AuthServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request){
        RegisterResponse response = authService.register(request);
        return response;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest loginRequest){
        LoginResponse response = authService.login(loginRequest);
        return response;
    }


}
