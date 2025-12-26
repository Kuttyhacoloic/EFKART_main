package com.efarmkart.app.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.efarmkart.app.model.adminModel.AdminUser;
import com.efarmkart.app.service.adminService.AdminUserService;

import lombok.RequiredArgsConstructor;
@Service 
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

    private final AdminUserService adminUserService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AdminUser adminUser = adminUserService.getAdminByUserName(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return User.withUsername(adminUser.getUsername())
                .password(adminUser.getPassword()) // already encoded in DB
                .roles(adminUser.getRole().toString())
                .build();
    }
}
