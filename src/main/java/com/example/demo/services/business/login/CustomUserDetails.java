package com.example.demo.services.business.login;

import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import com.example.demo.model.DMLogin;
import com.example.demo.model.DMRoleAuthorization;

public class CustomUserDetails extends User {
    private static final long serialVersionUID = 1L;
    private final DMLogin user;

    public CustomUserDetails(DMLogin user) {
        super(user.getId(), user.getPass(), buildAuthorities(user));
        this.user = user;
    }

    private static List<SimpleGrantedAuthority> buildAuthorities(DMLogin user) {
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();

        // Thêm role với prefix "ROLE_"
        if (user.getRole() != null && user.getRole().getRoleName() != null) {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + user.getRole().getRoleName()));
            
            // Thêm tất cả các permission của role
            if (user.getRole().getPermissions() != null) {
                List<SimpleGrantedAuthority> permissions = user.getRole().getPermissions()
                    .stream()
                    .map(DMRoleAuthorization::getId) // ví dụ: "admin_full"
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());
                authorities.addAll(permissions);
            }
        }

        return authorities;
    }

    public DMLogin getUser() {
        return user;
    }

    @Override
    public String getPassword() {
        return user.getPass();
    }

    @Override
    public String getUsername() {
        return user.getId();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
