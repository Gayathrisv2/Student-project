package com.example.Student.Service;

import java.util.List;

import java.io.ByteArrayInputStream;


//import java.util.List;

import com.example.Student.Model.StudentIO;

public interface StudentService {

	StudentIO saveStudent(StudentIO student);

	 List<StudentIO> viewAllStudents();
	
//	String loginStudent(String email, String password);

	String updateStudent(StudentIO student);
//
//	String deleteStudent(StudentIO student);
//
//	String deleteStudentById(Long id);
//
	ByteArrayInputStream exportStudentsToExcel();

	ByteArrayInputStream exportStudentsToPdf();

	String registerStudent(StudentIO student);


//	List<StudentIO> dashboardData(StudentDashboardIO studentDashboardIO);
//
//	List<StudentIO> getStudents(StudentDashboardIO studentDashboardIO);
}
