package com.knowledgeplatform.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Data
@Getter
@Setter
public class RegisterResponse {

    private String message;
    private UUID userId;
    private String email;
}