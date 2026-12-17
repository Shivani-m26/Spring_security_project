package com.spring_security.demo;


import com.spring_security.demo.model.User;
import com.spring_security.demo.service.RegisterService;
import com.spring_security.demo.service.myUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {


    @Autowired
    private RegisterService service;




    @PostMapping("register")
    public User register_user(@RequestBody User user){
        System.out.println("controller reached");
       User saved_user=service.saveUser(user);
        return saved_user;



    }

}
