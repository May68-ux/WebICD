package com.example.demo.services.business.login;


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
    public UserDetails loadUserByUsername(String id) throws UsernameNotFoundException {
        DMLogin user = dao.findById(id)
                          .orElseThrow(() -> new UsernameNotFoundException("User not found: " + id));
        return new CustomUserDetails(user);
    }


}


