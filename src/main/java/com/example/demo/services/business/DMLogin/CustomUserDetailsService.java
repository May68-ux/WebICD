package com.example.demo.services.business.DMLogin;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.dao.DMLoginDAO;
import com.example.demo.model.DMLogin;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final DMLoginDAO dao;

   
    public CustomUserDetailsService(DMLoginDAO dao) {
        this.dao = dao;
        System.out.println("✅ CustomUserDetailsService initialized");
    }
    
    

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        DMLogin user = dao.findById(username)
                          .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        System.out.println("Load user: " + user.getId() + ", pass: " + user.getPass());

        return User.withUsername(user.getId())   // <-- gọi static method User.withUsername()
                   .password(user.getPass())
                   .roles(user.getRole().getRoleName().toUpperCase())                // hoặc lấy role tương ứng
                   .build();
    }
}


