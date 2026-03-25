package com.example.Student.Controller;

import org.springframework.http.MediaType;

import java.io.ByteArrayInputStream;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//import com.example.Student.Model.LoginRequest;
//import com.example.Student.Model.StudentDashboardIO;
import com.example.Student.Model.StudentIO;
import com.example.Student.Service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")

public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/register")
    public ResponseEntity<StudentIO> saveStudent(@Valid @RequestBody StudentIO student) {
        student.setDate(LocalDate.now());
        StudentIO saved = studentService.saveStudent(student);
        return ResponseEntity.ok(saved);
    }
    
    @PutMapping("/update")
    public String updateStudent(@Valid @RequestBody StudentIO student) {
        return studentService.updateStudent(student);
    }

    @GetMapping("/viewall")
    public ResponseEntity<List<StudentIO>> viewAllStudents() {
        return ResponseEntity.ok(studentService.viewAllStudents());
    }
//    @DeleteMapping("/delete")
//    public String deleteStudent(@RequestBody StudentIO student) {
//        return studentService.deleteStudent(student);
//    }

//   
//
    @GetMapping("/export")
    public ResponseEntity<InputStreamResource> exportStudentsToExcel() {

        ByteArrayInputStream stream = studentService.exportStudentsToExcel();

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=students.xlsx");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.parseMediaType("application/octet-stream"))
                .body(new InputStreamResource(stream));
    }


    @GetMapping("/export-pdf")
    public ResponseEntity<InputStreamResource> exportStudentsToPdf() {

        ByteArrayInputStream stream = studentService.exportStudentsToPdf();

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=students.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(stream));
    }


//    
//    @PostMapping("/filter")
//    public List<StudentIO> getStudents(@RequestBody StudentDashboardIO studentDashboardIO) {
//        return studentService.getStudents(studentDashboardIO);
//    }

}
