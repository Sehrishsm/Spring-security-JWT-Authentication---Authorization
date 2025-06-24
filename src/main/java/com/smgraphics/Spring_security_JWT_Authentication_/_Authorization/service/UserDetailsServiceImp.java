package com.smgraphics.Spring_security_JWT_Authentication_._Authorization.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.smgraphics.Spring_security_JWT_Authentication_._Authorization.repository.UserRepository;

@Service
public class UserDetailsServiceImp implements UserDetailsService{
    private final UserRepository userRepository;
    public UserDetailsServiceImp(UserRepository userRepository){
        this.userRepository =userRepository;
    }
  @Override  
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Implement the logic to load user details by username
        // This typically involves fetching the user from the database
        // and returning a UserDetails object.
        return userRepository.findByUsername(username).orElseThrow(( )-> new UsernameNotFoundException("User not found")); // Replace with actual implementation
    }
}
