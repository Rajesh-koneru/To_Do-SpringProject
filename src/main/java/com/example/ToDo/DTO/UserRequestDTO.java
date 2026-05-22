package com.example.ToDo.DTO;

public class UserRequestDTO {

    private String username;
    private String email;
    private String password;

    UserRequestDTO() {}
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }

}
