package com.example.Student.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Student.Model.DocumentUpload;

public interface DocumentRepository extends JpaRepository<DocumentUpload, Long> {
	Optional<DocumentUpload> findByDocumentName(String documentName);
	
	List<DocumentUpload> findByStudent_Id(Long studentId);
	
	boolean existsByStudent_Id(Long studentId);
}
