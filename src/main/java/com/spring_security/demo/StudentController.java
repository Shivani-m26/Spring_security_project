package com.spring_security.demo;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

   List<Student> list_of_student=new ArrayList<>(List.of(
           new Student(1,"shivani",11),
           new Student(2,"deva",10),
           new Student(3,"gopal",12)
   ));

   @GetMapping("csrf_token")
   public CsrfToken gettoken(HttpServletRequest httpServletRequest){
       return (CsrfToken) httpServletRequest.getAttribute("_csrf");
   }

   @GetMapping("students")
   public List<Student> get_students(){
       return list_of_student;
   }

   @PostMapping("students")
    public void add_students(@RequestBody Student student){
       list_of_student.add(student);
   }
}
