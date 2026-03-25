package com.example.Student.Security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.Student.Model.UserAdmin;
import com.example.Student.Repository.ValidationAdmin;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private ValidationAdmin validRepository;

    @Override
    public UserDetails loadUserByUsername(String username) {
        UserAdmin userAdmin = validRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new org.springframework.security.core.userdetails.User(
        		userAdmin.getUsername(),
        		userAdmin.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_USER"))
        );
    }
}