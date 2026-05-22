package com.example.ToDo.controllers;

import com.example.ToDo.DTO.UserRequestDTO;
import com.example.ToDo.services.Login;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;

@RestController
@RequestMapping("/v1")
public class loginController {

    private Login login;

    public loginController(Login login){
        this.login=login;
    }

    @PostMapping("/login")
    public String login(@RequestBody UserRequestDTO user) {

        String response=login.doLogin(user);
        return response;
    }
    @GetMapping("/home")
    public String home(){
        return "Home Page";
    }

}
