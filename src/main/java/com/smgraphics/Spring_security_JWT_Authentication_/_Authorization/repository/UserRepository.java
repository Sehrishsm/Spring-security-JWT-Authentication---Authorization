package com.smgraphics.Spring_security_JWT_Authentication_._Authorization.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smgraphics.Spring_security_JWT_Authentication_._Authorization.model.User;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Integer>{
    Optional<User> findByUsername(String username);
}
