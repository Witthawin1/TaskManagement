package org.example.taskmanagement.dtos;

import lombok.Data;

@Data
public class LoginDTO {
    private String username;
    private String password;
    public String email;
}
