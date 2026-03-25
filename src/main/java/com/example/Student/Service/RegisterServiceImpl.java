package com.example.Student.Service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student.Model.StudentIO;
import com.example.Student.Repository.StudentRepository;

@Service
public class RegisterServiceImpl implements RegisterService{

	@Autowired
    private StudentRepository studentRepository;
	
	@Override
    public StudentIO register(StudentIO student) {
		student.setDate(LocalDate.now()); 
        return studentRepository.save(student);
    }


}
