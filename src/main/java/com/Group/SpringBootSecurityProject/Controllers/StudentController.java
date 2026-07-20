package com.Group.SpringBootSecurityProject.Controllers;

import com.Group.SpringBootSecurityProject.Models.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
public class StudentController {

    List<Student> stud = new ArrayList<>(List.of(
            new Student(1,"Kartik",80),
            new Student(2,"Ananya",90)));
    @RequestMapping("/Students")
    public List<Student> GetAllStudent(){
        return stud ;
    }

    @PostMapping("/Students")
    public List<Student> AddStudent(@RequestBody Student student){
        stud.add(student);
        return stud;
    }

    @GetMapping("/csrf-token")
    public CsrfToken GetCsrfToken(HttpServletRequest request){

        return (CsrfToken) request.getAttribute("_csrf");
    }
}
