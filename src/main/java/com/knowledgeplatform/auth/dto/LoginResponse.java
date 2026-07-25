package com.knowledgeplatform.auth.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {
    private String firstName;
    private String lastName;
    private String email;
    private String id;
}
