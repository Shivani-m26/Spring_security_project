package com.spring_security.demo.service;


import com.spring_security.demo.Repository.UserRepo;
import com.spring_security.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class RegisterService {

    @Autowired
    private UserRepo repo;
    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);


    public User saveUser( User user) {
        //encrupting password
        System.out.println("service reached");

        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);

    }

}
