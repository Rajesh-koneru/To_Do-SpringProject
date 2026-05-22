package com.example.ToDo.services;


import com.example.ToDo.DTO.UserRequestDTO;
import com.example.ToDo.Projections.LoginUserDetails;
import com.example.ToDo.Repository.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Login {

    private final userRepository userRepository;

    public Login(userRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String doLogin(UserRequestDTO u) {

        LoginUserDetails user = userRepository.findByEmail(u.getEmail());

        System.out.println("User data: " + user);

        if (user == null) {
            return "User not found";
        }

        if (user.getPassword().equals(u.getPassword())) {
            System.out.println("Email: " + u.getEmail());
            System.out.println("Login successful");
            return "User logged in successfully";
        }

        return "Password incorrect";
    }
}
