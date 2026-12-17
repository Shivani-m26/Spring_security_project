package com.spring_security.demo.Repository;

import com.spring_security.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;



public interface UserRepo extends JpaRepository<User, Integer> {

    User findByusername(String username);
}
