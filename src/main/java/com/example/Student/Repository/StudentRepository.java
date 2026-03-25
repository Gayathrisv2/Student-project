package com.example.Student.Repository;

//import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Student.Model.StudentIO;

@Repository
public interface StudentRepository extends JpaRepository<StudentIO, Long> {
	
//	Optional<StudentIO> findByEmail(String email);

//	List<StudentIO> findByDate(LocalDate date);
//
//	List<StudentIO> findByDateBetween(LocalDate from, LocalDate to);
//
//	List<StudentIO> findByID(long id);
//
//	List<StudentIO> findByName(String name);
//
//	List<StudentIO> findByStandard(String standard);
}
