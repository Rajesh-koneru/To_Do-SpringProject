package com.example.ToDo.Repository;

import com.example.ToDo.Entities.users;
import com.example.ToDo.Projections.LoginUserDetails;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepository extends JpaRepository<users,Long> {

    LoginUserDetails findByEmail(String email);
    users findById(long id);
    users findByUsername(String username);


}
