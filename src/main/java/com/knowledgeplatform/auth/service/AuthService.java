package com.knowledgeplatform.auth.service;

import com.knowledgeplatform.auth.dto.RegisterRequest;
import com.knowledgeplatform.common.UserStatus;
import com.knowledgeplatform.exception.CustomException;
import com.knowledgeplatform.security.SecurityConfig;
import com.knowledgeplatform.user.entity.User;
import com.knowledgeplatform.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SecurityConfig securityConfig;

    public void register(RegisterRequest request) throws CustomException {
        if(userRepository.findUserByEmail(request.getEmail()).isPresent()){
            throw new CustomException(HttpStatus.CONFLICT,"Email is already exist");
        }
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setStatus(UserStatus.ACTIVE);
        if(!request.getPassword().equals(request.getConfirmPassword())){
            throw new CustomException(HttpStatus.CONFLICT, "Password should match");
        }
        String hash = securityConfig.passwordEncoder().encode(request.getPassword());
        user.setPasswordHash(hash);
        user.setRole("USER");

        userRepository.save(user);
    }

}
