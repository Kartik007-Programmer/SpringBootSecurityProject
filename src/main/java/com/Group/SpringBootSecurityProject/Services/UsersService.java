package com.Group.SpringBootSecurityProject.Services;


import com.Group.SpringBootSecurityProject.Models.Users;
import com.Group.SpringBootSecurityProject.Repo.UserRepo;
import jdk.swing.interop.SwingInterOpUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Service;

import java.sql.SQLOutput;

@Service
public class UsersService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepo repo;

    public Users Registor(Users users){
        return repo.save(users);
    }

    public String VerifyUser(Users users) {
        Authentication authentication =
                authenticationManager
                        .authenticate(new UsernamePasswordAuthenticationToken(users.getUsername(),users.getPassword()));
//        System.out.println(users.getUsername());
        if (authentication.isAuthenticated()) return jwtService.genrateToken(users.getUsername());
        return "Fail";
    }
}
