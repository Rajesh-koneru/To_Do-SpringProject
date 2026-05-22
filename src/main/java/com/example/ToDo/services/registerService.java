package com.example.ToDo.services;


import com.example.ToDo.DTO.UserRequestDTO;
import com.example.ToDo.DTO.userResponseDTO;
import com.example.ToDo.Entities.users;
import com.example.ToDo.Projections.LoginUserDetails;
import com.example.ToDo.Repository.userRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class registerService {

    private userRepository u1;
    private PasswordEncoder hashPassword;


    public registerService(userRepository u1, PasswordEncoder hashPassword) {
        this.u1 = u1;
        this.hashPassword = hashPassword;
    }

    public String createUser(UserRequestDTO user){
        System.out.println(user.getUsername()+user.getEmail());
        String password=hashPassword.encode(user.getPassword());

        System.out.println(password);
        users u=new users(user.getUsername(),password,user.getEmail());
        System.out.println(user.getUsername());

        users savedUser=u1.save(u);

        if(savedUser!=null){
            return  "the user is registered successfully";
        }
        return "the user  is not registered";
    }


    //getting user by email
    public userResponseDTO getuser(UserRequestDTO userdata){

        LoginUserDetails user=u1.findByEmail(userdata.getEmail());
        if(user!=null) {
            System.out.println(user.getUsername());
            System.out.println(user.getId());
            userResponseDTO userResonse1 = new userResponseDTO(user.getUsername(), user.getPassword(), user.getEmail(),"user found");
            return userResonse1;
        }
        userResponseDTO userResponse = new userResponseDTO("","","","user not found");
        return userResponse;
    }
    public userResponseDTO getUserById(long id){

        users user=u1.findById(id);
        if(user!=null) {
            System.out.println(user.getUsername());
            userResponseDTO userResonse1 = new userResponseDTO(user.getUsername(), user.getPassword(), user.getEmail(),"user found");
            return userResonse1;
        }
        userResponseDTO userResponse = new userResponseDTO("","","","user not found");
        return userResponse;
    }




}
