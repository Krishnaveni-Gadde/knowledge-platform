package com.knowledgeplatform.auth.service;

import com.knowledgeplatform.auth.dto.LoginRequest;
import com.knowledgeplatform.auth.dto.LoginResponse;
import com.knowledgeplatform.auth.dto.RegisterRequest;
import com.knowledgeplatform.auth.dto.RegisterResponse;
import com.knowledgeplatform.common.UserStatus;
import com.knowledgeplatform.exception.CustomException;
import com.knowledgeplatform.security.SecurityConfig;
import com.knowledgeplatform.user.entity.User;
import com.knowledgeplatform.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SecurityConfig securityConfig;

    private AuthService authService;


    @Override
    public RegisterResponse register(RegisterRequest request) throws CustomException {
        if (userRepository.findUserByEmail(request.getEmail()).isPresent()) {
            throw new CustomException(HttpStatus.CONFLICT, "Email is already exist");
        }
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setStatus(UserStatus.ACTIVE);
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new CustomException(HttpStatus.CONFLICT, "Password should match");
        }
        String hash = securityConfig.passwordEncoder().encode(request.getPassword());
        user.setPasswordHash(hash);
        user.setRole("USER");

        User savedUser = userRepository.save(user);
        RegisterResponse response = new RegisterResponse();
        response.setEmail(savedUser.getEmail());
        response.setUserId(savedUser.getId());
        response.setMessage("User Creation Successfully Completed");
        return response;
    }

    @Override
    public LoginResponse login(LoginRequest loginRequest) throws CustomException {
        User user = userRepository.findUserByEmail(loginRequest.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
        if (!securityConfig.passwordEncoder().matches(
                loginRequest.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid Password");
        }
        LoginResponse response = new LoginResponse();
        response.setMessage("Login Successful");
        response.setToken("Token generation will be next");
        return response;

    }

}
