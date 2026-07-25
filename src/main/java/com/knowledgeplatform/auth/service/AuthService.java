package com.knowledgeplatform.auth.service;

import com.knowledgeplatform.auth.dto.LoginRequest;
import com.knowledgeplatform.auth.dto.LoginResponse;
import com.knowledgeplatform.auth.dto.RegisterRequest;
import com.knowledgeplatform.auth.dto.RegisterResponse;
import com.knowledgeplatform.exception.CustomException;
import org.springframework.stereotype.Service;


public interface AuthService {
    public RegisterResponse register(RegisterRequest registerRequest) throws CustomException;

    public LoginResponse login(LoginRequest loginRequest);
}
