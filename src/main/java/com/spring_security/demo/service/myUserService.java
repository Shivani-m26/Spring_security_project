package com.spring_security.demo.service;

import com.spring_security.demo.Repository.UserRepo;
import com.spring_security.demo.model.User;
import com.spring_security.demo.model.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class myUserService implements UserDetailsService {



    @Autowired
    private UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user=repo.findByusername(username);
        if(user==null){
            System.out.println("user 404 not found");
            throw new UsernameNotFoundException("not found");
        }
        //principal means current user

        return new UserPrincipal(user);
    }


}
