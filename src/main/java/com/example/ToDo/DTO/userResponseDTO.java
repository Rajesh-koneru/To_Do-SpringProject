package com.example.ToDo.DTO;

public class userResponseDTO {
    private String username;
    private String password;
    private String email;
    private String message;

    public userResponseDTO(String username,String password,String email,String message) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.message=message;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public String getEmail() {
        return email;
    }
    public String getMessage() {
        return message;
    }

}
