package com.example.ToDo.controllers;


import com.example.ToDo.DTO.UserRequestDTO;
import com.example.ToDo.DTO.userResponseDTO;
import com.example.ToDo.services.registerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1")
public class registrationController {

    private registerService r1;
    @Autowired
    public void setRegisterService(registerService r1) {
        this.r1 =r1;
    }

    @PostMapping("/register")
    public String UserRegisterController(@RequestBody UserRequestDTO u) {
        String response=r1.createUser(u);
        System.out.println(response);
        return response;

    }
    @GetMapping
    public String register_page(){
        return "register page";
    }
    @GetMapping("/getuser")
    public userResponseDTO getuserController(@RequestBody UserRequestDTO u1){
        userResponseDTO response=r1.getuser(u1);
        System.out.println(response);
        return response;
    }
    @GetMapping("/getuser/{id}")
    public userResponseDTO getuserControllerByid(@PathVariable("id") long id){
        userResponseDTO response=r1. getUserById(id);
        System.out.println(response.getUsername());
        return response;
    }





}
