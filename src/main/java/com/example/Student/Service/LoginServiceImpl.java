package com.example.Student.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Student.Model.UserAdmin;
import com.example.Student.Model.ValidationIO;
import com.example.Student.Repository.ValidationAdmin;
import com.example.Student.Security.JwtUtil;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private ValidationAdmin validationAdmin;
    
    @Autowired
    private JwtUtil jwtUtil;
    	
        @Autowired
        private PasswordEncoder passwordEncoder;

        @Override
        public ValidationIO login(ValidationIO input) {

            System.out.println("========== LOGIN DEBUG START ==========");
            System.out.println("INPUT USERNAME = " + input.getUsername());
            System.out.println("INPUT PASSWORD = " + input.getPassword());

            UserAdmin user = validationAdmin
                    .findByUsername(input.getUsername())
                    .orElse(null);

            System.out.println("USER FROM DB = " + user);

            if (user == null) {
                System.out.println("❌ USER NOT FOUND");
                System.out.println("========== LOGIN DEBUG END ==========");
                return null;
            }

            System.out.println("DB PASSWORD (HASH) = " + user.getPassword());

            boolean match = passwordEncoder.matches(
                    input.getPassword(),
                    user.getPassword()
            );

            System.out.println("PASSWORD MATCH RESULT = " + match);

            if (!match) {
                System.out.println("❌ PASSWORD DOES NOT MATCH");
                System.out.println("========== LOGIN DEBUG END ==========");
                return null;
            }

            System.out.println("✅ LOGIN SUCCESS");
            System.out.println("========== LOGIN DEBUG END ==========");

            return input;
        }
    }
