package com.spring_security.demo;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecureClass {

    @GetMapping("hi")
    public String sayHello(HttpServletRequest req){
        return "Hello user" +req.getSession().getId();
    }
    @GetMapping("hello")
    public String sayHi(HttpServletRequest req){
        return "Hello user" +req.getSession().getId();
    }


}
