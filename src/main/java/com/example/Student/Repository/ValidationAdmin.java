package com.example.Student.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Student.Model.UserAdmin;

public interface ValidationAdmin extends JpaRepository<UserAdmin, String> {

	Optional<UserAdmin> findByUsername(String username);
}
