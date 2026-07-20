package com.Group.SpringBootSecurityProject.Services;

import com.Group.SpringBootSecurityProject.Models.UserPrincipals;
import com.Group.SpringBootSecurityProject.Models.Users;
import com.Group.SpringBootSecurityProject.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users users = repo.findByUsername(username);

        if (users == null){
            System.out.println("User Not Found.");
            throw new UsernameNotFoundException("User Not Found");
        }

        return new UserPrincipals(users);
    }
}
