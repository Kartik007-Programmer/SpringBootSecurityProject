package com.Group.SpringBootSecurityProject.Controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @RequestMapping("/")
    public String HiHello(HttpServletRequest request){
        return "<h1> Wellcome to Home Page</h1> <br>" +
                "<h2> Hello This is Spring Boot Security Project. </h2> <br>" +
                "<h3> Your Session id: "+request.getSession().getId()+"</h3>";
    }

}
