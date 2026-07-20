package com.Group.SpringBootSecurityProject.Controllers;

import com.Group.SpringBootSecurityProject.Models.Users;
import com.Group.SpringBootSecurityProject.Services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsersController {

    @Autowired
    UsersService service;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(11);

    @PostMapping("/registor")
    public Users Registor(@RequestBody Users users){
        users.setPassword(encoder.encode(users.getPassword()));
        return service.Registor(users) ;
    }

    @PostMapping("/login")
    public String Login(@RequestBody Users users){

        return service.VerifyUser(users);
    }
}
