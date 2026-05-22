package com.example.ToDo.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller

public class TemplateController {

    @GetMapping("/todo/login")
    public String loginPage(){
        return "Login";
    }
}
